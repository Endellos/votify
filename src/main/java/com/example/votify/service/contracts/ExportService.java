package com.example.votify.service.contracts;

import org.springframework.stereotype.Service;

@Service
public interface ExportService {

    void export(Long flowId);
}
