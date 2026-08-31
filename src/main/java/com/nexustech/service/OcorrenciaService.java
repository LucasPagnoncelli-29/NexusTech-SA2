package com.nexustech.service;

import com.nexustech.dto.LaudoTecnicoDTO;
import com.nexustech.entity.LaudoTecnicoEntity;
import com.nexustech.mapper.LaudoMapper;
import com.nexustech.repository.LaudoRepository;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OcorrenciaService {

    private final ChatModel chatModel;
    private final SanitizerService sanitizerService;
    private final LaudoMapper laudoMapper;
    private final LaudoRepository laudoRepository;
    private final VectorStore vectorStore;

    public OcorrenciaService(ChatModel chatModel,
                             SanitizerService sanitizerService,
                             LaudoMapper laudoMapper,
                             LaudoRepository laudoRepository,
                             VectorStore vectorStore) {

        this.chatModel = chatModel;
        this.sanitizerService = sanitizerService;
        this.laudoMapper = laudoMapper;
        this.laudoRepository = laudoRepository;
        this.vectorStore = vectorStore;
    }

    public LaudoTecnicoEntity processarESalvar(String relatoBruto) {

        // Sanitiza o relato
        String relatoHigienizado = sanitizerService.higienizar(relatoBruto);

        BeanOutputConverter<LaudoTecnicoDTO> converter =
                new BeanOutputConverter<>(LaudoTecnicoDTO.class);

        SystemMessage systemMessage = new SystemMessage(
                "Você é um engenheiro de manutenção da NexusTech Industries. " +
                "Analise o relato operacional e gere um parecer técnico estruturado. " +
                "A gravidade deve ser classificada como BAIXA, MEDIA, ALTA ou CRITICA.\n" +
                converter.getFormat()
        );

        UserMessage userMessage =
                new UserMessage("Relato: " + relatoHigienizado);

        Prompt prompt = new Prompt(List.of(systemMessage, userMessage));

        String respostaIA = chatModel.call(prompt)
                .getResult()
                .getOutput()
                .getText();

        LaudoTecnicoDTO dto = converter.convert(respostaIA);

        LaudoTecnicoEntity entity = laudoMapper.toEntity(dto);

        // Por enquanto salva apenas no PostgreSQL
        return laudoRepository.save(entity);
    }

    public List<LaudoTecnicoEntity> listarHistorico() {
        return laudoRepository.findAll();
    }

    public List<LaudoTecnicoEntity> listarCriticos() {
        return laudoRepository.findByPararProducaoTrue();
    }
}