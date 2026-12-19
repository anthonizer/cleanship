package com.cleanship.rating.service.infrastructure.persistence.model;

import java.util.Set;

public record ZoneData(String name, Set<SubdivisionData> subdivisions) {}
