package com.yervi.peminjaman.application.queries;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.yervi.peminjaman.application.Query;
import com.yervi.peminjaman.application.QueryHandler;
import com.yervi.peminjaman.dto.PeminjamanDTO;
import com.yervi.peminjaman.repository.PeminjamanRepository;

/**
 * Query for getting all Peminjaman
 * Returns DTO list, not raw entities (CQRS compliant)
 */
public class GetAllPeminjamanQuery implements Query<List<PeminjamanDTO>> {
}

/**
 * Handler for GetAllPeminjamanQuery
 */
@Component
class GetAllPeminjamanHandler implements QueryHandler<GetAllPeminjamanQuery, List<PeminjamanDTO>> {

    @Autowired
    private PeminjamanRepository peminjamanRepository;

    @Override
    public List<PeminjamanDTO> handle(GetAllPeminjamanQuery query) {
        return peminjamanRepository.findAll().stream()
                .map(PeminjamanDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
