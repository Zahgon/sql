/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.scheduler.model;

import java.io.IOException;
import java.time.Instant;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.opensearch.core.xcontent.ToXContent;
import org.opensearch.core.xcontent.XContentBuilder;
import org.opensearch.jobscheduler.spi.ScheduledJobParameter;
import org.opensearch.jobscheduler.spi.schedule.Schedule;
import org.opensearch.sql.spark.rest.model.LangType;
import org.opensearch.sql.spark.scheduler.parser.IntervalScheduleParser;

/**
 * Represents a job request to refresh index.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScheduledAsyncQueryJobRequest extends AsyncQuerySchedulerRequest implements ScheduledJobParameter {

    // Constant fields for JSON serialization
    public static final String ACCOUNT_ID_FIELD = "accountId";

    public static final String JOB_ID_FIELD = "jobId";

    public static final String DATA_SOURCE_NAME_FIELD = "dataSource";

    public static final String SCHEDULED_QUERY_FIELD = "scheduledQuery";

    public static final String QUERY_LANG_FIELD = "queryLang";

    public static final String LAST_UPDATE_TIME_FIELD = "lastUpdateTime";

    public static final String SCHEDULE_FIELD = "schedule";

    public static final String ENABLED_TIME_FIELD = "enabledTime";

    public static final String LOCK_DURATION_SECONDS = "lockDurationSeconds";

    public static final String JITTER = "jitter";

    public static final String ENABLED_FIELD = "enabled";

    private final Schedule schedule;

    @Builder(builderMethodName = "scheduledAsyncQueryJobRequestBuilder")
    public ScheduledAsyncQueryJobRequest(String accountId, String jobId, String dataSource, String scheduledQuery, LangType queryLang, // Use the OpenSearch Schedule type
    Schedule schedule, boolean enabled, Instant lastUpdateTime, Instant enabledTime, Long lockDurationSeconds, Double jitter) {
        super(accountId, jobId, dataSource, scheduledQuery, queryLang, schedule, enabled, lastUpdateTime, enabledTime, lockDurationSeconds, jitter);
        this.schedule = schedule;
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getLastUpdateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getEnabledTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Schedule getSchedule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long getLockDurationSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Double getJitter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XContentBuilder toXContent(XContentBuilder builder, ToXContent.Params params) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ScheduledAsyncQueryJobRequest fromAsyncQuerySchedulerRequest(AsyncQuerySchedulerRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
