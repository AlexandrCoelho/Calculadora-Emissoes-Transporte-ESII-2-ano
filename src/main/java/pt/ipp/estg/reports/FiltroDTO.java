package pt.ipp.estg.reports;

import pt.ipp.estg.enums.ModoTransporte;

public record FiltroDTO(ModoTransporte modo, Double distanciaMin, Double distanciaMax, Double cargaMin, Double cargaMax,
                        Double emissaoMin, Double emissaoMax) {
}
