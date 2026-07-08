package com.multiappklyxty.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.multiappklyxty.domain.Application;
import com.multiappklyxty.dto.ApplicationDTO;
import com.multiappklyxty.dto.ApplicationSearchDTO;
import com.multiappklyxty.dto.ApplicationPageDTO;
import com.multiappklyxty.dto.ApplicationConvertCriteriaDTO;
import com.multiappklyxty.service.GenericService;
import com.multiappklyxty.dto.common.RequestDTO;
import com.multiappklyxty.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ApplicationService extends GenericService<Application, Integer> {

	List<Application> findAll();

	ResultDTO addApplication(ApplicationDTO applicationDTO, RequestDTO requestDTO);

	ResultDTO updateApplication(ApplicationDTO applicationDTO, RequestDTO requestDTO);

    Page<Application> getAllApplications(Pageable pageable);

    Page<Application> getAllApplications(Specification<Application> spec, Pageable pageable);

	ResponseEntity<ApplicationPageDTO> getApplications(ApplicationSearchDTO applicationSearchDTO);
	
	List<ApplicationDTO> convertApplicationsToApplicationDTOs(List<Application> applications, ApplicationConvertCriteriaDTO convertCriteria);

	ApplicationDTO getApplicationDTOById(Integer applicationId);



	
}
