package com.jomondb.expert.service

import com.jomondb.expert.domain.Expert

interface ExpertService{
    fun getAllExperts(): List<Expert>

    fun createExpert(experts: Expert): Expert

    fun findExpertById(id: Int): Expert?
}