# MLT Global Quest — Premium Edition

## Product intent
A premium, mobile-first Medical Laboratory Technology learning platform with a single discovery surface and a consistent path from foundations to professional competency. The ₹4,999 figure is a target product-value positioning, not a claim that payments, subscription entitlement, or a finished commercial course are implemented.

## Branch and preservation
- Legacy repository state is preserved on `archive/pre-premium-edition-2026-12-28`.
- Fresh development takes place on `premium-edition`.
- Legacy files are not deleted from the original `main` branch.
- The Premium Edition currently lives under `premium/` so it can be reviewed without replacing the existing production homepage.

## Navigation contract
1. Premium home → one Complete Learning Map.
2. Learning Map → one selected subject.
3. Subject → Basic → Core → Advanced → Professional.
4. Stage → topic → previous / next topic.
5. End of a stage → next stage; end of a subject → next subject.
6. Every screen must provide a route back to the Learning Map.
7. Subject discovery must not be duplicated in multiple homepage sections.

## 27 subject domains
1. Hematology
2. Clinical Biochemistry
3. Medical Microbiology
4. Clinical Pathology & Body Fluids
5. Immunology & Serology
6. Molecular Diagnostics
7. Histopathology
8. Cytology
9. Blood Bank & Transfusion Medicine
10. Parasitology
11. Laboratory Instrumentation
12. Quality Management & QC
13. Laboratory Safety & Biosafety
14. LIS, Data & Automation
15. Research Methodology & Biostatistics
16. Clinical Correlation & Integrated Diagnostics
17. International Standards & Professional Development
18. Human Anatomy
19. Human Physiology
20. Histology
21. General Pathology
22. Cell Biology & Genetics
23. Phlebotomy & Pre-analytical Science
24. Laboratory Mathematics & Statistics
25. Clinical Toxicology & Therapeutic Drug Monitoring
26. Blood Gas & Point-of-Care Testing
27. Laboratory Management, Ethics & Communication

## Curriculum standard for every topic
- Learning outcomes and prerequisite knowledge
- Accurate definitions and scientific mechanisms
- Clear labelled diagrams and visual explanations
- Methods, instrumentation, specimen requirements and limitations
- Quality control, quality assurance and common errors
- Clinical correlations and result interpretation
- Practical workflow and professional safety context
- Revision summary, MCQs, explanations and PYQs where verified
- English-first teaching with concise Hinglish support

## Build gates
A subject is not complete merely because its title or topic outline exists. It must pass:
- Content completeness and scientific review
- Diagram and mobile layout review
- Working internal, previous/next and cross-subject navigation
- Functional quizzes and progress persistence
- Keyboard/accessibility and reduced-motion checks
- Link/anchor audit and production deployment verification

## Current implementation status
- Created a fresh premium home-map foundation in `premium/index.html`.
- Includes 27 subject entry cards, search and category filters, four-stage pathway, topic sequence controls, local progress tracking and responsive orbital visual styling.
- The current lesson panel is a structured learning shell. It is not yet the complete authored curriculum; topic-specific scientific content, verified diagrams, full MCQ banks, PYQs, practical modules, authentication, payment and admin features remain to be built.
- Current progress is stored locally in the browser and is not yet synchronized across devices or accounts.

## Planned development sequence
1. Finalize design system, navigation and responsive accessibility.
2. Author one subject fully at a time, beginning with foundational MLT domains.
3. Add reviewed SVG diagrams and practical workflows.
4. Add MCQs, explanations, verified PYQs and mock assessments.
5. Add secure accounts, cloud progress sync and admin content management.
6. Add subscription/payment only after legal, security and product requirements are designed and tested.
7. Run complete browser testing and production readiness checks before replacing any existing live site.
