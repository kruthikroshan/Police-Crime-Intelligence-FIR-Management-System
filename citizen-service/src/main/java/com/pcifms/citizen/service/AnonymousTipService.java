package com.pcifms.citizen.service;

import com.pcifms.citizen.model.AnonymousTip;
import com.pcifms.citizen.repository.AnonymousTipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AnonymousTipService {
    private final AnonymousTipRepository tipRepository;

    public AnonymousTip submitTip(AnonymousTip tip) {
        tip.setTipCode("TIP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        tip.setStatus("RECEIVED");
        return tipRepository.save(tip);
    }

    public Optional<AnonymousTip> getTipByCode(String code) {
        return tipRepository.findByTipCode(code);
    }

    public List<AnonymousTip> getAllTips() {
        return tipRepository.findAll();
    }

    public AnonymousTip updateTipStatus(String id, String status) {
        AnonymousTip tip = tipRepository.findById(id).orElseThrow();
        tip.setStatus(status);
        return tipRepository.save(tip);
    }
}
