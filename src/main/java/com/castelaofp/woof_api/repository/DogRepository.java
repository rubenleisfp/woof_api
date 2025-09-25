package com.castelaofp.woof_api.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.castelaofp.woof_api.dto.DogDto;

@Repository
public class DogRepository {

	public List<DogDto> getDogs() {
		List<DogDto> dogs = new ArrayList<DogDto>();
		dogs.add(new DogDto("Koda",2,"https://res.cloudinary.com/dbus18fik/image/upload/v1708358246/woof/koda.jpg","Eating treats on the terrace"));
		dogs.add(new DogDto("Lola",16,"https://res.cloudinary.com/dbus18fik/image/upload/v1708358246/woof/lola.jpg","Barking at Daddy"));
		dogs.add(new DogDto("Frankie",2,"https://res.cloudinary.com/dbus18fik/image/upload/v1708358246/woof/frankie.jpg","Stealing socks"));
		dogs.add(new DogDto("Nox",8,"https://res.cloudinary.com/dbus18fik/image/upload/v1708358246/woof/nox.jpg","Meeting new animals"));
		dogs.add(new DogDto("Faye",8,"https://res.cloudinary.com/dbus18fik/image/upload/v1708358246/woof/faye.jpg","Digging in the garden"));
		dogs.add(new DogDto("Bella",14,"https://res.cloudinary.com/dbus18fik/image/upload/v1708358246/woof/bella.jpg","Chasing sea foam"));
		dogs.add(new DogDto("Moana",2,"https://res.cloudinary.com/dbus18fik/image/upload/v1708358246/woof/moana.jpg","Bothering her paw-rents"));
		dogs.add(new DogDto("Tzeitel",7,"https://res.cloudinary.com/dbus18fik/image/upload/v1708358246/woof/tzeitel.jpg","Sunbathing"));
		dogs.add(new DogDto("Leroy",4,"https://res.cloudinary.com/dbus18fik/image/upload/v1708358246/woof/leroy.jpg","Sleeping in dangerous places"));
		return dogs;
	}
	
}
