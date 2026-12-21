server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal

Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)

These files are part of the Guided Intelligence Architecture Implementation Project GiAI 1.1 Yorkton Code Fractal 1.1.42 tool used to produce
the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.

The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-1.1-ycf-core Service interfaces and implementations; they are
Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
code base.  Eventually they will be replaced by giai-core's refactored TeaVM-compliant enhancements to the old CFLib code base. That effort is ongoing and well
under way to completing the first cut of the interface specifications for the initial implementation. A key change to the 1.1 code base is that it is going to
be fully re-entrant and highly concurrent through the extensive use and reliance on the IGiAIMt* interface implementations.  There will be no single-threaded
code remaining in the system when the effort is complete; even the invocation of service methods defined in a model for a Table will be safe to execute in a
highly concurrent fashion, yet guarantee predictably reliable results at each step of the way through the dynamic lifecycle of a piece of information in the
GiAI systems.

The initial refactoring and rework of the old CFCore code sees it becoming the fractalai module, with all of the member classes predictably using "FAI" in their
names to distinguish themselves from other code modules when in use by programmers and system implementations base on the new services available.  Only the essence
of CFCore will remain in the logic of how Contexts are constructed in nested call stacks of ScopeDef references and relies on the combination of the name, the table
interface of the current GenDef, and the table interface of the scoping ScopeDef to search for matching invocation candidates during processing of the system.  This
core code will see a bit of modification with the use of an "expects" feature for the GenItem implementations that specify what kind of GenRule is expected by the item
and how to process that particular type of GenItem when encountered.  This in turn will be used to implement a revisioning of the "switch" operative that filters the
candidates found by the possible supported expects clauses, complaining if none of the expects clauses matches the data, and using the expects handler for that
category of information to process the expansion of the switch operative. As the expansion is itself a compiled GelItem or GelItemSequence, it can implement whatever
logic you like. I'm thinking of a highly specialized type of switch statement in the future GEL syntax:

	switch Verb case ValueOrNameOfVerbToEvaluate minconfidence m maxcondidence x VerbToFire [case ...] [default VerbToFire]

Similarly, the other common GEL expansion constructs will be enhanced with confidence evaluation:

	reference minconfidence m maxconfidence x EvalReferenceVerb nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 EvalReferenceVerb2 [default EvalReferenceVerbDefault]

Generally embedded confidence specifications on individual rules will evaluate the confidence of the current GenDef as specified by the confidence evaluation
specifications for the GenDef in the system. If there is a confidence calculation specified for the rule itself, that value is considered when deciding which
case(s) to fire, and if not, the default confidence calculations for the GenDef's Oid are evaluated to decide which case(s) to fire. Note that at least one of
minconfidence and maxconfidence must be specified in all cases, that minconfidence must be less than or equal to maxconfidence, and that the system groups the
confidence cases by minconfidence, sub-sorted by maxconfidence, and evaluates any qualified expansion firings in that sequence of operation. There is no longer
going to be a presumption of only firing one expansion in response to a rule being triggered.  Personally, I think this is the most powerful Guided Intelligence
Architecture Implementation feature to ever be added since the concept of CFCore was initially proven viable, and, once suitably tuned, highly performant.

	minconfidence m maxconfidence x VerbToFire nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 VerbToFire2 [default VerbToFireDefault]

Both the GiAI 1.1 Ethical Library General Public License and GiAI 1.1 Ethical General Public License code bases can be licensed on a per-component basis by contacting
Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiating the Commercial Licenses on the components you require for your application development plans.
Unlike most GPL or LGPL projects, all of the code in GiAI itself is from my own efforts as of 2026-12-20, though often inspired and guided by online information
and sources, as well as interactions with the people I've worked with over the years. That allows a "clean" Commercial License with one author.

GiAI 1.1 Yorkton Code Fractal is an "ethical" project because all of the source code involved require that users, developers, integrators, or distributors
of any kind that rely on code from this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada,
usually through Canadian Charter of Rights cases. The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the
right to make political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public. These rights don't just apply to Canadian
Citizens, but to anybody who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme
Court of Canada rulings is that the GiAI Ethical license DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS
guaranteed by the Canadian Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any
level of government in Canada or elsewhere.

Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)

LICENSE INFORMATION

The GiAI 1.1 Yorkton Code Fractal 2.13 and 1.1 Executable jars and Command Scripts are licensed under the GiAI Ethical General Public License, Version 1.1 or later, or under a GiAI Ethical
Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) The shared jars are licensed the same as the source
code modules that produce the jars in question. The utility scripts, including the various "all" and "All" scripts, are licensed under the Apache 2.0 License, as they are
intended to be copied, modified, and customized to fit the deployment environment and operating system. To purchase GiAI 1.1 Ethical Commercial Licenses, contact Mark Stephen
Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian legal
currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The specific terms
of the Commercial License grants are negotiated on a per-client basis.

GiAI 1.1 Yorkton Code Fractal 2.13 and 3.1 are "ethical" projects because all of the source code requires that users, developers, integrators, or distributors of any kind rely on
from this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian
Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides
solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious
choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada
that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical
license DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human
Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.

No exceptions.

Our Human Rights are a key aspect of what it means to be Canadian.

Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
or even possess GiAI technology.


COMMERCIAL LICENSE OPTIONS

In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
direct employees of the organization may even use the resulting software.

In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
organizational or business partners that you may have.

In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
and code base.

In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
the terms of the license have to be renegotiated and adjusted accordingly.

Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
Commercial License applicable to the source code files in question.

The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
driver data as applicable to the module and/or sub-elements of the module.

	https://msobkow.github.io/mark-stephen-sobkows-licenses/

	https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
	https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
	https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
	https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
	https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
	https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
	https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
	https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
	https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt

You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:

    http://gnu.org/

Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
and limitations under the Licenses.

If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
at mail:mark.sobkow@gmail.com.

SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
