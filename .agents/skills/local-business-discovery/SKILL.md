---
name: local-business-discovery
description: Discover active local businesses for B2B services using lawful public business directories and first-party sources, with a focus on businesses that may lack a professional website.
---
# Local business discovery

## Purpose
Find real, active businesses that could benefit from a website or digital upgrade. The target is qualified business opportunities, not the largest possible raw record count.

## Source strategy
- Start with the requested geography, industry and business type.
- Use lawful public business sources such as official business registers, municipal or trade directories, OpenStreetMap-derived listings, chambers of commerce, and the business's own public pages.
- Respect each source's terms, access limits, robots rules and privacy requirements. Do not bypass login, CAPTCHAs, rate limits or technical restrictions.
- Do not scrape Google Maps or social platforms in ways that violate their terms. Use permitted search interfaces, APIs or manual research.
- Prefer first-party sources and cross-check important details with a second independent source.
- Do not use paid databases, actors, APIs, proxies or subscriptions unless the user explicitly approves the cost first.

## Required fields
Business name, category, town/region/country, public business website status, source URL, evidence date, public business contact route if available, active-status evidence, and confidence level.

## Quality rules
- Distinguish "no website found" from "confirmed no website".
- Mark uncertain, duplicate, closed, relocated and chain/franchise records.
- Do not invent missing contact details.
- Keep source provenance for every record.
- Return a small test batch before scaling collection.
