package com.webdev2.runner;

import com.webdev2.model.Owner;
import com.webdev2.model.Pet;
import com.webdev2.model.Veterinarian;
import com.webdev2.repository.OwnerRepository;
import com.webdev2.repository.PetRepository;
import com.webdev2.repository.VeterinarianRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Component
public class PetDataSeeder implements CommandLineRunner {
    private final PetRepository petRepository;
    private final OwnerRepository ownerRepository;
    private final VeterinarianRepository veterinarianRepository;

    public PetDataSeeder(
            PetRepository petRepository,
            OwnerRepository ownerRepository,
            VeterinarianRepository veterinarianRepository
    ) {
        this.petRepository = petRepository;
        this.ownerRepository = ownerRepository;
        this.veterinarianRepository = veterinarianRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (ownerRepository.count() == 0) {
            ownerRepository.save(new Owner("Maria Santos", "09181112222"));
            ownerRepository.save(new Owner("Carlos Mendoza", "09172223333"));
            ownerRepository.save(new Owner("Elena Cruz", "09193334444"));
        }
        if (veterinarianRepository.count() == 0) {
            veterinarianRepository.save(new Veterinarian("Dr. Reyes", "Surgery", 3));
            veterinarianRepository.save(new Veterinarian("Dr. Villanueva", "General Practice", 3));
            veterinarianRepository.save(new Veterinarian("Dr. Ramos", "Dermatology", 3));
        }
        if (petRepository.count() == 0) {
            List<Owner> owners = ownerRepository.findAll();
            List<Pet> initialPets = List.of(
                    new Pet("MC-1001", "Buddy", "Dog", "Golden Retriever"),
                    new Pet("MC-1002", "Luna", "Cat", "Siamese"),
                    new Pet("MC-1003", "Max", "Dog", "German Shepherd"),
                    new Pet("MC-1004", "Milo", "Cat", "Persian")
            );
            for (int i = 0; i < initialPets.size(); i++) {
                Pet pet = initialPets.get(i);
                if (!owners.isEmpty()) {
                    pet.setOwner(owners.get(i % owners.size()));
                }
                petRepository.save(pet);
            }
        }
    }
}
