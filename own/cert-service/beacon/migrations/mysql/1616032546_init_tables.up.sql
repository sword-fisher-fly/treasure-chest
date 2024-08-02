CREATE TABLE IF NOT EXISTS `certificates` (
    `serial_number` varbinary(128) NOT NULL,
    `authority_key_identifier` varbinary(128) NOT NULL,
    `ca_label` varbinary(128) DEFAULT NULL,
    `status` varbinary(128) NOT NULL,
    `reason` int DEFAULT NULL,
    `expiry` timestamp NULL DEFAULT '1970-01-01 08:00:00',
    `revoked_at` timestamp NULL DEFAULT '1970-01-01 08:00:00',
    `pem` varbinary(4096) NOT NULL,
    `issued_at` timestamp NULL DEFAULT '1970-01-01 08:00:00',
    `not_before` timestamp NULL DEFAULT '1970-01-01 08:00:00',
    `metadata` json DEFAULT NULL,
    `sans` json DEFAULT NULL,
    `common_name` text,
    PRIMARY KEY (`serial_number`,`authority_key_identifier`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='证书';

CREATE TABLE IF NOT EXISTS `ocsp_responses` (
    `serial_number` varbinary(128) NOT NULL,
    `authority_key_identifier` varbinary(128) NOT NULL,
    `body` varbinary(4096) NOT NULL,
    `expiry` timestamp NULL DEFAULT '1970-01-01 08:00:00',
    PRIMARY KEY (`serial_number`,`authority_key_identifier`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='ocsp响应';

