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
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OcorrenciaService {

    private final ChatModel chatModel;
    private final SanitizerService sanitizerService;
    private final LaudoMapper laudoMapper;
    private final LaudoRepository laudoRepository;

    public OcorrenciaService(ChatModel chatModel, SanitizerService sanitizerService,
                              LaudoMapper laudoMapper, LaudoRepository laudoRepository) {
        this.chatModel = chatModel;
        this.sanitizerService = sanitizerService;
        this.laudoMapper = laudoMapper;
        this.laudoRepository = laudoRepository;
    }

    public LaudoTecnicoEntity processarESalvar(String relatoBruto) {
        // Passo A: sanitiza LGPD
        String relatoHigienizado = sanitizerService.higienizar(relatoBruto);

        // Passo B: chama a IA com saída estruturada
        BeanOutputConverter<LaudoTecnicoDTO> converter = new BeanOutputConverter<>(LaudoTecnicoDTO.class);

        SystemMessage systemMessage = new SystemMessage(
                "Você é um engenheiro de manutenção da NexusTech Industries. " +
                "Analise o relato operacional e gere um parecer técnico estruturado. " +
                "A gravidade deve ser classificada como: BAIXA, MEDIA, ALTA ou CRITICA.\n" +
                converter.getFormat()
        );
        UserMessage userMessage = new UserMessage("Relato: " + relatoHigienizado);
        Prompt prompt = new Prompt(List.of(systemMessage, userMessage));
        String respostaIA = chatModel.call(prompt).getResult().getOutput().getText();

        // Passo C: JSON -> DTO
        LaudoTecnicoDTO dto = converter.convert(respostaIA);

        // Passo D: DTO -> Entity
        LaudoTecnicoEntity entity = laudoMapper.toEntity(dto);

        // Passo E: salva no banco
        return laudoRepository.save(entity);
    }

    public List<LaudoTecnicoEntity> listarHistorico() {
        return laudoRepository.findAll();
    }

    public List<LaudoTecnicoEntity> listarCriticos() {
        return laudoRepository.findByPararProducaoTrue();
    }
}