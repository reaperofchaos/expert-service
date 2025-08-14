package com.jomondb.expert.service.mappers

import com.jomondb.expert.dataobject.ExpertDTO
import com.jomondb.expert.domain.Expert

class ExpertMapper {
    fun Expert.toExpertDTO() = ExpertDTO(
        ID = ID,
        FirstName = first_name,
        MiddleName = middle_name,
        LastName = last_name,
        Suffix = Suffix
    )

    fun ExpertToExpertDTO(expert: Expert): ExpertDTO {
        return expert.toExpertDTO()
    }

    fun listExpertToListExpertDTO(expertList: List<Expert>): List<ExpertDTO>{
        var dtoList = mutableListOf<ExpertDTO>()
        expertList.forEach{it->dtoList.add(it.toExpertDTO())}
        return dtoList;
    }

    fun ExpertDTO.toExpert() = Expert(
        ID = ID,
        first_name = FirstName,
        middle_name = MiddleName,
        last_name = LastName,
        Suffix = Suffix
    )


    fun ExpertDTOToExpert(expertDTO: ExpertDTO): Expert{
        return expertDTO.toExpert()
    }

    fun listExpertDTOToListExpert(expertDTOList: List<ExpertDTO>): List<Expert>{
        var expertList = mutableListOf<Expert>()
        expertDTOList.forEach{it->expertList.add(it.toExpert())}
        return expertList;
    }

}