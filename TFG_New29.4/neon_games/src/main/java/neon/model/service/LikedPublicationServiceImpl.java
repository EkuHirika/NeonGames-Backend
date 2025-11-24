package neon.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import neon.model.entities.LikedPublication;
import neon.model.repository.LikedPublicationRepository;
import neon.model.repository.PublicationRepository;
import neon.model.repository.UserRepository;

@Service
public class LikedPublicationServiceImpl implements LikedPublicationService{

	@Autowired
	private LikedPublicationRepository likedPublicationRepository;
	
	@Autowired
	private PublicationRepository publicationRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public List<LikedPublication> getLikedPublication(int iduser, int type) {
		return likedPublicationRepository.findByUserId(iduser, type);
	}

	@Override
	public LikedPublication getLikeByPublicationAndUser(int pubId, int userId) {
		return likedPublicationRepository.getLikeByPublicationAndUser(pubId, userId);
	}

	@Override
	public void addLike(int pubId, int userId) {
		LikedPublication likedPublication = new LikedPublication();
        likedPublication.setPublication(publicationRepository.findById(pubId).orElse(null));
        likedPublication.setUser(userRepository.findById(userId).orElse(null));
        
        likedPublicationRepository.save(likedPublication);
	}

	@Override
	public void removeLike(LikedPublication likedPublication) {
		likedPublicationRepository.delete(likedPublication);
	}

}
