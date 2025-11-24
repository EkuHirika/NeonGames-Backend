package neon.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.entities.UserType;
import neon.model.repository.UserTypeRepository;

@Service
public class UserTypeServiceImpl implements UserTypeService{

	@Autowired
	private UserTypeRepository userTypeRepository;
	
	@Override
	public UserType getType(int userType) {
		return userTypeRepository.findById(userType).orElse(null);
	}

}
