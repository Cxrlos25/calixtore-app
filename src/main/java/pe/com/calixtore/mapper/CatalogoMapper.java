package pe.com.calixtore.mapper;

import pe.com.calixtore.dto.FormatoDto;
import pe.com.calixtore.dto.FranquiciaDto;
import pe.com.calixtore.dto.LineaDto;
import pe.com.calixtore.dto.MarcaDto;
import pe.com.calixtore.dto.FiguraDto;
import pe.com.calixtore.entity.FormatoEntity;
import pe.com.calixtore.entity.FranquiciaEntity;
import pe.com.calixtore.entity.LineaEntity;
import pe.com.calixtore.entity.MarcaEntity;
import pe.com.calixtore.entity.FiguraEntity;

public final class CatalogoMapper {

    private CatalogoMapper() {
    }

    public static FormatoEntity toEntity(FormatoDto.Request request) {
        return FormatoEntity.builder()
            .nombre(request.nombre())
            .descripcion(request.descripcion())
            .estado(request.estado())
            .build();
    }

    public static void update(FormatoEntity entity, FormatoDto.Request request) {
        entity.setNombre(request.nombre());
        entity.setDescripcion(request.descripcion());
        entity.setEstado(request.estado());
    }

    public static FormatoDto.Response toResponse(FormatoEntity entity) {
        return new FormatoDto.Response(
            entity.getIdFormato(),
            entity.getNombre(),
            entity.getDescripcion(),
            entity.getEstado());
    }

    public static FranquiciaEntity toEntity(
        FranquiciaDto.Request request, FormatoEntity formato) {
        return FranquiciaEntity.builder()
            .formato(formato)
            .nombre(request.nombre())
            .descripcion(request.descripcion())
            .estado(request.estado())
            .build();
    }

    public static void update(
        FranquiciaEntity entity,
        FranquiciaDto.Request request,
        FormatoEntity formato) {
        entity.setFormato(formato);
        entity.setNombre(request.nombre());
        entity.setDescripcion(request.descripcion());
        entity.setEstado(request.estado());
    }

    public static FranquiciaDto.Response toResponse(FranquiciaEntity entity) {
        return new FranquiciaDto.Response(
            entity.getIdFranquicia(),
            entity.getFormato().getIdFormato(),
            entity.getFormato().getNombre(),
            entity.getNombre(),
            entity.getDescripcion(),
            entity.getEstado());
    }

    public static MarcaEntity toEntity(MarcaDto.Request request) {
        return MarcaEntity.builder()
            .nombre(request.nombre())
            .descripcion(request.descripcion())
            .estado(request.estado())
            .build();
    }

    public static void update(MarcaEntity entity, MarcaDto.Request request) {
        entity.setNombre(request.nombre());
        entity.setDescripcion(request.descripcion());
        entity.setEstado(request.estado());
    }

    public static MarcaDto.Response toResponse(MarcaEntity entity) {
        return new MarcaDto.Response(
            entity.getIdMarca(),
            entity.getNombre(),
            entity.getDescripcion(),
            entity.getEstado());
    }

    public static LineaEntity toEntity(
        LineaDto.Request request, MarcaEntity marca) {
        return LineaEntity.builder()
            .marca(marca)
            .nombre(request.nombre())
            .descripcion(request.descripcion())
            .estado(request.estado())
            .build();
    }

    public static void update(
        LineaEntity entity, LineaDto.Request request, MarcaEntity marca) {
        entity.setMarca(marca);
        entity.setNombre(request.nombre());
        entity.setDescripcion(request.descripcion());
        entity.setEstado(request.estado());
    }

    public static LineaDto.Response toResponse(LineaEntity entity) {
        return new LineaDto.Response(
            entity.getIdLinea(),
            entity.getMarca().getIdMarca(),
            entity.getMarca().getNombre(),
            entity.getNombre(),
            entity.getDescripcion(),
            entity.getEstado());
    }

    public static FiguraEntity toEntity(
        FiguraDto.Request request,
        FranquiciaEntity franquicia,
        LineaEntity linea) {
        return FiguraEntity.builder()
            .franquicia(franquicia)
            .linea(linea)
            .nombre(request.nombre())
            .personaje(request.personaje())
            .escala(request.escala())
            .precio(request.precio())
            .stockActual(request.stockActual())
            .imagenUrl(request.imagenUrl())
            .estado(request.estado())
            .build();
    }

    public static void update(
        FiguraEntity entity,
        FiguraDto.Request request,
        FranquiciaEntity franquicia,
        LineaEntity linea) {
        entity.setFranquicia(franquicia);
        entity.setLinea(linea);
        entity.setNombre(request.nombre());
        entity.setPersonaje(request.personaje());
        entity.setEscala(request.escala());
        entity.setPrecio(request.precio());
        entity.setStockActual(request.stockActual());
        entity.setImagenUrl(request.imagenUrl());
        entity.setEstado(request.estado());
    }

    public static FiguraDto.Response toResponse(FiguraEntity entity) {
        return new FiguraDto.Response(
            entity.getIdFigura(),
            entity.getFranquicia().getIdFranquicia(),
            entity.getFranquicia().getNombre(),
            entity.getFranquicia().getFormato().getIdFormato(),
            entity.getFranquicia().getFormato().getNombre(),
            entity.getLinea().getIdLinea(),
            entity.getLinea().getNombre(),
            entity.getLinea().getMarca().getIdMarca(),
            entity.getLinea().getMarca().getNombre(),
            entity.getNombre(),
            entity.getPersonaje(),
            entity.getEscala(),
            entity.getPrecio(),
            entity.getStockActual(),
            entity.getImagenUrl(),
            entity.getEstado(),
            entity.getVersion());
    }
}
