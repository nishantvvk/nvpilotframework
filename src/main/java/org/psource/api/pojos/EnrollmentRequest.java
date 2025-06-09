package org.psource.api.pojos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class EnrollmentRequest {
    private Election election;
    private String enrollment_context_type;
    private boolean include_benefits_in_response;
    private boolean include_related_coverage_changes;
    private boolean life_event_completed;
    private long org_benefit_id;

    public EnrollmentRequest(Election election, String enrollment_context_type, boolean include_benefits_in_response,
                             boolean include_related_coverage_changes, boolean life_event_completed, long org_benefit_id) {
        this.election = election;
        this.enrollment_context_type = enrollment_context_type;
        this.include_benefits_in_response = include_benefits_in_response;
        this.include_related_coverage_changes = include_related_coverage_changes;
        this.life_event_completed = life_event_completed;
        this.org_benefit_id = org_benefit_id;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class Election {
        private long coverage_level_id;
        private List<Long> dependent_ids;
        private long org_plan_id;

        public Election(long coverage_level_id, List<Long> dependent_ids, long org_plan_id) {
            this.coverage_level_id = coverage_level_id;
            this.dependent_ids = dependent_ids;
            this.org_plan_id = org_plan_id;
        }

    }
}
