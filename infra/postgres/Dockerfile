# Project database image (ADR-020): PostgreSQL 18 + PostGIS 3 from the PostgreSQL apt repository.
# The base image is pinned by digest of the multi-architecture index (linux/amd64 and linux/arm64).
FROM postgres:18-bookworm@sha256:d010eedf02d9fddccef1645e12d6ea4154b2b412606e130bc2149740613fcbc0

# The PostgreSQL apt repository is already configured in the base image.
RUN apt-get update \
    && apt-get install -y --no-install-recommends postgresql-18-postgis-3 \
    && rm -rf /var/lib/apt/lists/*

# Runs once, on an empty data directory only.
COPY --chmod=755 initdb/ /docker-entrypoint-initdb.d/
