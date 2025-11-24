package neon.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.entities.PublicationType;
import neon.model.repository.PublicationTypeRepository;

@Service
public class PublicationTypeServiceImpl implements PublicationTypeService{
	
	@Autowired
	private PublicationTypeRepository publicationTypeRepository;

	@Override
	public PublicationType getType(int publicationType) {
		return publicationTypeRepository.findById(publicationType).orElse(null);
	}
	
}
