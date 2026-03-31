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

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service layer for {@link Owner} domain operations.
 *
 * @author Spring PetClinic Contributors
 */
@Service
public class OwnerService {

	private final OwnerRepository ownerRepository;

	public OwnerService(OwnerRepository ownerRepository) {
		this.ownerRepository = ownerRepository;
	}

	@Transactional(readOnly = true)
	public Owner findById(int id) {
		return ownerRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Owner not found with id: " + id
					+ ". Please ensure the ID is correct " + "and the owner exists in the database."));
	}

	@Transactional(readOnly = true)
	public Page<Owner> findByLastName(String lastName, Pageable pageable) {
		return ownerRepository.findByLastNameStartingWith(lastName, pageable);
	}

	@Transactional
	public void save(Owner owner) {
		ownerRepository.save(owner);
	}

}
