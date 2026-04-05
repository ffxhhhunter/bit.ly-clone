package ly.bit.clone.logging.specification;

import ly.bit.clone.logging.dto.business.BusinessSearchCriteria;
import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.entity.BusinessLog;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class BusinessSpecification {
    public static Specification<BusinessLog> useSearchMode(SearchMode searchMode, BusinessSearchCriteria businessSearchCriteria) {
        return switch (searchMode) {
            case SOFT -> useSoftSearchMode(businessSearchCriteria);
            case STRICT -> useStrictSearchMode(businessSearchCriteria);
        };
    }

    private static Specification<BusinessLog> useSoftSearchMode(BusinessSearchCriteria businessSearchCriteria) {
        return (root, query, criteriaBuilder) -> {
            Predicate[] predicates = getPredicateArray(root, query, criteriaBuilder, businessSearchCriteria);
            return criteriaBuilder.or(predicates);
        };
    }

    private static Specification<BusinessLog> useStrictSearchMode(BusinessSearchCriteria businessSearchCriteria) {
        return (root, query, criteriaBuilder) -> {
            Predicate[] predicates = getPredicateArray(root, query, criteriaBuilder, businessSearchCriteria);
            return criteriaBuilder.and(predicates);
        };
    }

    private static Predicate[] getPredicateArray(Root<BusinessLog> root,
                                                 CriteriaQuery<?> query,
                                                 CriteriaBuilder criteriaBuilder,
                                                 BusinessSearchCriteria businessSearchCriteria) {
        List<Predicate> predicates = new ArrayList<>();

        if (businessSearchCriteria.getServiceNames() != null && !businessSearchCriteria.getServiceNames().isEmpty()) {
            predicates.add(root.get("serviceName").in(businessSearchCriteria.getServiceNames()));
        }
        if (businessSearchCriteria.getUserIds() != null && !businessSearchCriteria.getUserIds().isEmpty()) {
            predicates.add(root.get("userId").in(businessSearchCriteria.getUserIds()));
        }
        if (businessSearchCriteria.getCorrelationId() != null) {
            predicates.add(criteriaBuilder.equal(root.get("correlationId"), businessSearchCriteria.getCorrelationId()));
        }
        if (businessSearchCriteria.getFromDate() != null) {
            predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("timestamp"), businessSearchCriteria.getFromDate()));
        }
        if (businessSearchCriteria.getToDate() != null) {
            predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("timestamp"), businessSearchCriteria.getToDate()));
        }

        return predicates.toArray(new Predicate[0]);
    }
}
