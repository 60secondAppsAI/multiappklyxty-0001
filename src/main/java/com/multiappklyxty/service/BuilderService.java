package com.multiappklyxty.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.multiappklyxty.domain.Builder;
import com.multiappklyxty.dto.BuilderDTO;
import com.multiappklyxty.dto.BuilderSearchDTO;
import com.multiappklyxty.dto.BuilderPageDTO;
import com.multiappklyxty.dto.BuilderConvertCriteriaDTO;
import com.multiappklyxty.service.GenericService;
import com.multiappklyxty.dto.common.RequestDTO;
import com.multiappklyxty.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BuilderService extends GenericService<Builder, Integer> {

	List<Builder> findAll();

	ResultDTO addBuilder(BuilderDTO builderDTO, RequestDTO requestDTO);

	ResultDTO updateBuilder(BuilderDTO builderDTO, RequestDTO requestDTO);

    Page<Builder> getAllBuilders(Pageable pageable);

    Page<Builder> getAllBuilders(Specification<Builder> spec, Pageable pageable);

	ResponseEntity<BuilderPageDTO> getBuilders(BuilderSearchDTO builderSearchDTO);
	
	List<BuilderDTO> convertBuildersToBuilderDTOs(List<Builder> builders, BuilderConvertCriteriaDTO convertCriteria);

	BuilderDTO getBuilderDTOById(Integer builderId);



	
}
