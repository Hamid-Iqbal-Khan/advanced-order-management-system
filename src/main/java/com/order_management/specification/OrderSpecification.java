package com.order_management.specification;

import com.order_management.entity.Order;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

/**
 * WHY THIS CLASS EXISTS:
 * ---------------------
 * Builds dynamic SQL queries at runtime.
 * Avoids multiple repository methods.
 */
public class OrderSpecification {

    public static Specification<Order> search(String status) {

        return (Root<Order> root, CriteriaQuery<?> query, CriteriaBuilder cb) -> {

            // 🔥 Fix sorting issue safely
            if (query.getResultType() == Order.class) {
                CriteriaQuery<Order> orderQuery = (CriteriaQuery<Order>) query;
                orderQuery.select(root);
            }

            if (status != null && !status.isBlank()) {
                return cb.equal(root.get("status"), status);
            }

            return cb.conjunction();
        };
    }
}


