package ly.bit.clone.logging.specification;

import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.dto.technical.TechnicalSearchCriteria;
import ly.bit.clone.logging.entity.TechnicalLog;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class TechnicalSpecification {
    public static Specification<TechnicalLog> useSearchMode(SearchMode searchMode, TechnicalSearchCriteria searchCriteria) {
        return switch (searchMode) {
            case SOFT -> useSoftSearchMode(searchCriteria);
            case STRICT -> useStrictSearchMode(searchCriteria);
        };
    }

    private static Specification<TechnicalLog> useSoftSearchMode(TechnicalSearchCriteria searchCriteria) {
        return (root, query, criteriaBuilder) -> {
            Predicate[] predicates = getPredicateArray(root, query, criteriaBuilder, searchCriteria);
            return criteriaBuilder.or(predicates);
        };
    }

    private static Specification<TechnicalLog> useStrictSearchMode(TechnicalSearchCriteria searchCriteria) {
        return (root, query, criteriaBuilder) -> {
            Predicate[] predicates = getPredicateArray(root, query, criteriaBuilder, searchCriteria);
            return criteriaBuilder.and(predicates);
        };
    }

    private static Predicate[] getPredicateArray(Root<TechnicalLog> root,
                                                 CriteriaQuery<?> query,
                                                 CriteriaBuilder criteriaBuilder,
                                                 TechnicalSearchCriteria searchCriteria) {
        List<Predicate> predicates = new ArrayList<>();

        if (searchCriteria.getLevels() != null && !searchCriteria.getLevels().isEmpty()) {
            predicates.add(root.get("level").in(searchCriteria.getLevels()));
        }
        if (searchCriteria.getServiceNames() != null && !searchCriteria.getServiceNames().isEmpty()) {
            predicates.add(root.get("serviceName").in(searchCriteria.getServiceNames()));
        }
        if (searchCriteria.getCorrelationId() != null) {
            predicates.add(criteriaBuilder.equal(root.get("correlationId"), searchCriteria.getCorrelationId()));
        }
        if (searchCriteria.getFromDate() != null) {
            predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("timestamp"), searchCriteria.getFromDate()));
        }
        if (searchCriteria.getToDate() != null) {
            predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("timestamp"), searchCriteria.getToDate()));
        }

        return predicates.toArray(new Predicate[0]);
    }
}
