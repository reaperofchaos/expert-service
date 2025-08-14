package com.jomondb.expert.repository

import com.jomondb.expert.domain.Experts
import org.springframework.data.repository.CrudRepository

interface ExpertRepository : CrudRepository<Experts?, Int?> {
}