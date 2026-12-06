CREATE DATABASE IF NOT EXISTS crm_db;
USE crm_db;

CREATE TABLE IF NOT EXISTS companies (
  company_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  company_name VARCHAR(150) NOT NULL,
  industry VARCHAR(100),
  website VARCHAR(200),
  city VARCHAR(100),
  phone VARCHAR(30),
  status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE'
);

CREATE TABLE IF NOT EXISTS contacts (
  contact_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  company_id BIGINT NOT NULL,
  first_name VARCHAR(80) NOT NULL,
  last_name VARCHAR(80) NOT NULL,
  designation VARCHAR(100),
  email VARCHAR(150) NOT NULL UNIQUE,
  phone VARCHAR(30),
  CONSTRAINT fk_contact_company FOREIGN KEY (company_id)
    REFERENCES companies(company_id)
);

CREATE TABLE IF NOT EXISTS leads (
  lead_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  lead_source VARCHAR(100),
  company_id BIGINT NOT NULL,
  contact_id BIGINT NULL,
  assigned_to VARCHAR(100),
  created_date DATE NOT NULL,
  status VARCHAR(40) NOT NULL,
  rating VARCHAR(30),
  notes TEXT,
  CONSTRAINT fk_lead_company FOREIGN KEY (company_id)
    REFERENCES companies(company_id),
  CONSTRAINT fk_lead_contact FOREIGN KEY (contact_id)
    REFERENCES contacts(contact_id)
);

CREATE TABLE IF NOT EXISTS activities (
  activity_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  lead_id BIGINT NOT NULL,
  activity_type VARCHAR(50) NOT NULL,
  subject VARCHAR(150) NOT NULL,
  due_date DATE,
  completed_date DATE,
  outcome VARCHAR(200),
  notes TEXT,
  CONSTRAINT fk_activity_lead FOREIGN KEY (lead_id)
    REFERENCES leads(lead_id)
);

CREATE TABLE IF NOT EXISTS opportunities (
  opportunity_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  lead_id BIGINT NOT NULL,
  opportunity_name VARCHAR(150) NOT NULL,
  estimated_value DECIMAL(12,2) NOT NULL,
  expected_close_date DATE,
  stage VARCHAR(50) NOT NULL,
  probability INT,
  CONSTRAINT fk_opportunity_lead FOREIGN KEY (lead_id)
    REFERENCES leads(lead_id)
);
