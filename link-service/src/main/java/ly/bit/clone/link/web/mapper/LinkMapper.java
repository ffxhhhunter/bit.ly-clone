package ly.bit.clone.link.web.mapper;

import ly.bit.clone.link.web.dto.LinkResponse;
import ly.bit.clone.link.entity.Link;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LinkMapper {
    LinkResponse toResponse(Link link);
    List<LinkResponse> toResponseList(List<Link> links);
}
