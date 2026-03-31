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
package org.springframework.samples.petclinic.vet;

import java.util.Collection;
import java.util.List;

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
import static org.mockito.BDDMockito.given;

/**
 * Unit tests for {@link VetService}.
 */
@ExtendWith(MockitoExtension.class)
class VetServiceTests {

	@Mock
	private VetRepository vetRepository;

	@InjectMocks
	private VetService vetService;

	@Test
	void shouldFindAllVets() {
		Vet vet = new Vet();
		vet.setFirstName("James");
		vet.setLastName("Carter");
		given(vetRepository.findAll()).willReturn(List.of(vet));

		Collection<Vet> vets = vetService.findAll();

		assertThat(vets).hasSize(1);
		assertThat(vets.iterator().next().getLastName()).isEqualTo("Carter");
	}

	@Test
	void shouldFindAllVetsPaginated() {
		Vet vet = new Vet();
		vet.setFirstName("Helen");
		vet.setLastName("Leary");
		Pageable pageable = PageRequest.of(0, 5);
		given(vetRepository.findAll(pageable)).willReturn(new PageImpl<>(List.of(vet)));

		Page<Vet> result = vetService.findAll(pageable);

		assertThat(result.getContent()).hasSize(1);
		assertThat(result.getContent().get(0).getLastName()).isEqualTo("Leary");
	}

}
