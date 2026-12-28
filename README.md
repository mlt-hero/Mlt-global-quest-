# MLT Global Quest

**Learn · Explore · Diagnose · Master**

MLT Global Quest is an evolving medical laboratory technology learning platform designed to support structured learning from foundational concepts through advanced BMLT/MMLT-level study, diagnostic reasoning, and examination preparation.

> **Project status:** Early-stage static web learning platform. The repository currently contains standalone HTML learning pages. The homepage is the single subject-discovery entry point; the subject hub is a focused detail view. It is not yet a production-ready commercial app, and planned features must not be mistaken for implemented features.

## Vision

Build a polished, mobile-first learning product that combines:

- Comprehensive subject-wise MLT education.
- Clear explanations, morphology, principles, clinical correlations, and case-based reasoning.
- Examination preparation, topic-wise MCQs, and verified previous-year questions.
- Interactive visual learning for cells, tissues, microorganisms, instruments, and diagnostic concepts.
- Reliable learner progress, accounts, and content administration in future releases.
- A responsible, maintainable path toward a PWA and Android app.

## Current repository structure

| File | Current purpose |
|---|---|
| `index.html` | Entry page that redirects to the home dashboard. |
| `mlt-global-quest-home-dashboard.html` | Single canonical home entry: one premium Learning Map for all 27 subject worlds and their four-stage learning paths. |
| `mlt-global-quest-complete-subject-hub.html` | Focused lesson library: one selected subject at a time, with previous/next subject navigation and local-device progress tracking. |
| `mlt-global-quest-integrated-core.html` | Integrated foundational learning module. |
| `hematology-module-1.html` | Hematology foundation module. |
| `hematology-advanced-master.html` | Advanced hematology learning module. |
| `biochemistry-module-1.html` | Clinical biochemistry foundation module. |
| `microbiology-master-module-1.html` | Medical microbiology learning module. |
| `integrated-diagnostics-master-ii.html` | Integrated diagnostics module. |
| `integrated-master-iii-biochemistry-microbiology.html` | Advanced integrated biochemistry and microbiology module. |

### Subject roadmap coverage

The central Learning Map organizes these 27 areas: Hematology; Clinical Biochemistry; Medical Microbiology; Clinical Pathology and Body Fluids; Immunology and Serology; Molecular Diagnostics; Histopathology; Cytology; Blood Bank and Transfusion Medicine; Parasitology; Laboratory Instrumentation; Quality Management and QC; Laboratory Safety and Biosafety; Laboratory Information Systems, Data and Automation; Research Methodology and Biostatistics; Clinical Correlation and Integrated Diagnostics; International Standards and Professional Development; Human Anatomy; Human Physiology; Histology; General Pathology; Cell Biology and Genetics; Phlebotomy and Pre-analytical Science; Laboratory Mathematics and Statistics; Clinical Toxicology and Therapeutic Drug Monitoring; Blood Gas Analysis and Point-of-Care Testing; and Laboratory Management, Ethics and Communication.

**Important distinction:** a roadmap is a learning outline, not a completed textbook or fully implemented course. Each subject must be expanded with reviewed lessons, learning objectives, diagrams, practice questions, references, and assessments before it is advertised as complete.

## Implemented vs planned

### Present in the repository

- Standalone HTML pages with responsive layout rules.
- Home dashboard subject search and category filters.
- Links from the dashboard to the existing modules and subject roadmaps.
- Subject roadmap navigation and browser-local progress checklists.
- Selected learning modules with explanations, tables, cases, and/or quizzes.

### Not yet implemented as a complete product

- Scientifically accurate, interactive 3D/WebGL learning scenes for all 27 subjects (the current home map is a CSS 3D-style navigation experience).
- Central user accounts, authentication, and cloud-synced progress.
- A production backend, database, and secure content API.
- Admin/content-authoring dashboard.
- Payment gateway, subscriptions, and entitlement management.
- Full PWA installation/offline support and a packaged Android app.
- Automated test suite, accessibility audit, and formal security review.
- A complete, expert-reviewed lesson for every topic in all 18 subject areas.

## Learning and content quality principles

Every substantial lesson should aim to include:

1. Learning objectives and prerequisite concepts.
2. Definitions and foundational explanations.
3. Scientific principles and relevant morphology.
4. Specimen, method, and analytical considerations at an educational level.
5. Interpretation, limitations, interferences, and clinical correlation.
6. Common errors and quality-control concepts.
7. Exam-focused facts, MCQs, explanations, and revision prompts.
8. References with edition/version or access date where applicable.

Medical content must be reviewed against current authoritative textbooks, professional standards, manufacturer instructions, and applicable local requirements. Avoid presenting a single universal procedure where methods or institutional SOPs differ.

## Technology approach

The current site is primarily a collection of static HTML documents with embedded CSS and JavaScript. Keep the current simple deployment reliable while the product requirements are clarified. Introduce frameworks, a backend, a database, or 3D libraries only when they solve a defined need and can be maintained and tested.

Before choosing a production architecture, document requirements for accounts, privacy, progress synchronization, content updates, backups, analytics, payments, and access control.

## Development roadmap

1. **Audit and stabilize:** inventory pages, verify navigation, remove dead links, document known issues, and establish backups.
2. **Content architecture:** define a consistent lesson template, taxonomy, references, and review workflow.
3. **Core curriculum:** expand subjects systematically from foundation to advanced level.
4. **Assessment engine:** add question banks, explanations, mock tests, scoring, and review.
5. **Visual learning:** add purposeful interactive diagrams and validated 3D scenes where they improve understanding.
6. **Learner platform:** design secure accounts, cloud progress, bookmarks, and learner settings.
7. **Admin and operations:** content management, versioning, moderation, backups, and audit logs.
8. **Quality and launch:** accessibility, device/browser testing, performance, privacy, security, legal review, and release process.
9. **Commercial readiness:** original branding/assets, licensing checks, support process, pricing validation, and transparent terms.

## Local use and deployment

- Open `index.html` in a modern browser for a basic local preview.
- The project is currently structured as static HTML and can be hosted by a static-site provider such as Vercel or GitHub Pages.
- The production URL and deployment status should be verified in the hosting dashboard; a successful Git commit alone does not prove that a deployment is live.

## Safety and professional scope

This platform is for education. It does not replace accredited training, supervised laboratory practice, institutional SOPs, validated methods, professional judgement, or clinical advice. Real specimen handling, testing, result validation, and reporting must be performed only by trained and authorized personnel under applicable rules and supervision.

## Contribution and change discipline

- Back up before substantial structural changes.
- Prefer coherent, well-documented modules over unnecessary file fragmentation.
- Keep navigation targets valid when renaming or adding pages.
- Test changes on mobile and desktop before release.
- Record what is implemented, what is incomplete, and what is only planned.
- Do not publish copyrighted course material, images, question banks, or standards without appropriate rights.

---

**MLT Global Quest** — a long-term learning and product-development project. Build carefully, verify every release, and keep learning.
