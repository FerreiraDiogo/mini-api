package pro.sinatra.mini.infrastructure.mapper;

import org.mapstruct.Mapper;
import pro.sinatra.mini.application.dto.DiaMenorVendaDTO;
import pro.sinatra.mini.application.dto.FiltroRelatorioDTO;
import pro.sinatra.mini.application.dto.IntervaloDTO;
import pro.sinatra.mini.application.dto.MediaVendaSemanalDTO;
import pro.sinatra.mini.infrastructure.request.FiltroRelatorioRequest;
import pro.sinatra.mini.infrastructure.response.DiaMenorVendaResponse;
import pro.sinatra.mini.infrastructure.response.IntervaloResponse;
import pro.sinatra.mini.infrastructure.response.MediaVendaSemanalResponse;

@Mapper(componentModel = "spring")
public interface RelatorioMapper {

    FiltroRelatorioDTO toFiltroRelatorioDTO(FiltroRelatorioRequest request);
    FiltroRelatorioDTO.SemFusoHorario toFiltroRelatorioDTOSemFusoHorario(FiltroRelatorioRequest.SemFusoHorario request);

    IntervaloResponse toIntervaloResponse(IntervaloDTO dto);

    DiaMenorVendaResponse toDiaMenorVendaResponse(DiaMenorVendaDTO dto);

    MediaVendaSemanalResponse toMediaVendaSemanalResponse(MediaVendaSemanalDTO dto);
}
