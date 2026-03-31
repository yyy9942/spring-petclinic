/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.owner;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

/**
 * Unit tests for {@link OwnerService}.
 */
@ExtendWith(MockitoExtension.class)
class OwnerServiceTests {

	@Mock
	private OwnerRepository ownerRepository;

	@InjectMocks
	private OwnerService ownerService;

	@Test
	void shouldFindOwnerById() {
		Owner owner = new Owner();
		owner.setId(1);
		owner.setLastName("Franklin");
		given(ownerRepository.findById(1)).willReturn(Optional.of(owner));

		Owner found = ownerService.findById(1);

		assertThat(found.getLastName()).isEqualTo("Franklin");
	}

	@Test
	void shouldThrowWhenOwnerNotFound() {
		given(ownerRepository.findById(99)).willReturn(Optional.empty());

		assertThatThrownBy(() -> ownerService.findById(99)).isInstanceOf(IllegalArgumentException.class)
			.hasMessageContaining("Owner not found with id: 99");
	}

	@Test
	void shouldFindOwnersByLastName() {
		Owner owner = new Owner();
		owner.setLastName("Davis");
		Pageable pageable = PageRequest.of(0, 5);
		given(ownerRepository.findByLastNameStartingWith("Davis", pageable)).willReturn(new PageImpl<>(List.of(owner)));

		Page<Owner> result = ownerService.findByLastName("Davis", pageable);

		assertThat(result.getContent()).hasSize(1);
		assertThat(result.getContent().get(0).getLastName()).isEqualTo("Davis");
	}

	@Test
	void shouldSaveOwner() {
		Owner owner = new Owner();
		owner.setLastName("Schultz");

		ownerService.save(owner);

		then(ownerRepository).should().save(owner);
	}

}
