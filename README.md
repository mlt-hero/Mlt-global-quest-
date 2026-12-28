# MLT Global Quest

**International Medical Laboratory Science learning ecosystem**

MLT Global Quest is an evolving education and professional-development platform for medical laboratory science. Its direction combines academic learning, virtual laboratory experiences, career development, research resources, and AI-assisted learning.

> **Project status:** Existing static HTML learning platform under active architectural expansion. The repository contains working learning pages and interactive prototypes. It is not yet a production-ready commercial platform. Planned capabilities must never be described as already implemented.

## Product direction

The platform is organized around four connected divisions:

1. **MLT University** — foundational through advanced academic learning.
2. **Advanced Virtual Medical Lab** — microscopy, interactive models, instrument concepts, and safe educational simulations.
3. **Global Career Academy** — professional competencies, career pathways, communication, and specialization guidance.
4. **AI Intelligence Center** — grounded tutoring, search, practice, feedback, and learning assistance.

Research, innovation, professional standards, and the knowledge atlas are cross-platform capabilities.

## Academic architecture

The initial top-level taxonomy has ten branches:

1. Basic Medical Sciences
2. Hematology & Coagulation Sciences
3. Clinical Chemistry Sciences
4. Microbiological Sciences
5. Histopathology & Cellular Sciences
6. Transfusion & Immunohematology
7. Molecular & Advanced Diagnostics
8. Specialized Diagnostic Sciences
9. Laboratory Technology & Management
10. Research, Clinical & Emerging Sciences

There is no fixed total subject count. Subjects and specializations may expand as scientific knowledge and professional practice evolve. See [Product Architecture](docs/product-architecture.md) for the governing principles.

## Current repository structure

| File | Current purpose |
|---|---|
| `index.html` | Entry page that redirects to the home dashboard. |
| `mlt-global-quest-home-dashboard.html` | Canonical home and subject-discovery Learning Map. |
| `mlt-global-quest-complete-subject-hub.html` | Focused subject lesson view with subject-specific navigation and local progress tracking. |
| `mlt-global-quest-integrated-core.html` | Integrated foundational learning module. |
| `hematology-module-1.html` | Hematology foundation module. |
| `hematology-advanced-master.html` | Advanced hematology learning module. |
| `biochemistry-module-1.html` | Clinical biochemistry foundation module. |
| `microbiology-master-module-1.html` | Medical microbiology learning module. |
| `integrated-diagnostics-master-ii.html` | Integrated diagnostics module. |
| `integrated-master-iii-biochemistry-microbiology.html` | Advanced integrated biochemistry and microbiology module. |
| `rbc-3d-morphology-lab.html` | Interactive educational RBC morphology explorer. |
| `docs/product-architecture.md` | Product principles, taxonomy, learning model, quality gates, and open architecture decisions. |

## Current implementation boundary

### Present in the repository

- Standalone HTML pages with responsive layout rules.
- Home dashboard subject search and category filters.
- Subject roadmap navigation and browser-local progress checklists.
- Selected learning modules with explanations, tables, cases, and/or quizzes.
- An interactive CSS 3D-style learning map and a standalone RBC morphology explorer.

### Not yet implemented as a complete product

- Complete, expert-reviewed content across every subject and specialization.
- Scientifically validated interactive 3D/WebGL learning experiences across the curriculum.
- Central user accounts, authentication, and cloud-synced progress.
- Production backend, database, and secure content API.
- Admin and content-authoring dashboard with review/version workflows.
- Payment gateway, subscription management, and access entitlements.
- Full PWA/offline support and production Android application.
- Production AI services with source grounding, privacy controls, and usage governance.
- Complete automated testing, accessibility audit, and formal security review.
- Global faculty/research network and verified professional competency services.

## Learning resource quality

Substantial learning resources should include relevant elements from this set:

- Learning objectives and prerequisite concepts.
- Definitions and foundational explanations.
- Scientific principles and relevant morphology.
- Specimen, method, and analytical considerations at an educational level.
- Interpretation, limitations, interferences, and clinical correlation.
- Common errors and quality-control concepts.
- Exam-focused facts, MCQs, explanations, and revision prompts.
- References with edition/version or access date where applicable.

Not every topic needs every media type. Content must be reviewed against current authoritative textbooks, professional standards, manufacturer instructions, and applicable local requirements. Avoid presenting a single universal procedure where methods or institutional SOPs differ.

## Learner access principles

The proposed membership period is 12 months. This is subscription validity only, not a prescribed learning journey. During active membership, learners may open any available subject or topic without a compulsory sequence, attendance requirement, daily target, or monthly syllabus deadline.

Renewal is optional and may include a returning-learner discount under clearly disclosed terms. AI usage, live support, cloud services, progress retention, and other cost-sensitive services require transparent policies before commercial launch.

## Development and release quality gates

- Preserve existing working modules and navigation while evolving the product.
- Keep every topic under its correct subject and branch.
- Verify internal links, anchors, subject routing, cross-module links, mobile navigation, and JavaScript-driven navigation.
- Review scientific content, references, diagrams, and learning assessments.
- Test responsive behavior, accessibility, performance, and basic security.
- Clearly distinguish implemented, reviewed, planned, and unavailable capabilities.
- Back up before substantial structural changes and develop incrementally on a dedicated branch.
- Respect copyright and licensing for images, slides, question banks, standards, and other learning materials.

## Safety and professional scope

The platform is for education. It does not replace accredited training, supervised laboratory practice, institutional SOPs, validated methods, professional judgement, or clinical advice. Real specimen handling, testing, result validation, and reporting must be performed only by trained and authorized personnel under applicable rules and supervision.

---

**MLT Global Quest** — build carefully, verify every release, and keep learning.
