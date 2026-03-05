package com.examly.springapp.service;

import com.examly.springapp.model.Party;
import com.examly.springapp.repository.PartyRepository;
import com.examly.springapp.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PartyService {

    @Autowired
    private PartyRepository partyRepository;

    public Party createParty(Party party) {
        return partyRepository.save(party);
    }

    public List<Party> getAllParties() {
        return partyRepository.findAll();
    }

    public Party getPartyById(Long id) {
        return partyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Party with ID " + id + " not found"));
    }

    public Party updateParty(Long id, Party updatedParty) {
        Party existingParty = getPartyById(id);
        existingParty.setName(updatedParty.getName());
        existingParty.setRole(updatedParty.getRole());
        existingParty.setContactInfo(updatedParty.getContactInfo());
        existingParty.setCaseId(updatedParty.getCaseId());  // adjust if mapped differently
        return partyRepository.save(existingParty);
    }

    public void deleteParty(Long id) {
        Party existing = getPartyById(id);
        partyRepository.delete(existing);
    }
}
