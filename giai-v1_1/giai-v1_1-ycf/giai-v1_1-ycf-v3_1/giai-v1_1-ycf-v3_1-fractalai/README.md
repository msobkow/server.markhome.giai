server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42

Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)

These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
successfully runs the knowledge base and models for the GiAI 1.1 systems, subject to refactoring of the XML Schema definition documents referenced by the files
which comprise the knowledge base and models, Alpha 21 will be released based on this variant of the code, and the code under the github repository

	git://github.com/msobkow/server.markhome.giai.giaiycf

 will be decommissioned and no longer included in the line and source counts for the project as it will no longer be operational.

The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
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

Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
government of the nation in question and the implementation of the security considerations.

In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
if you violate International or Canadian Legal Restrictions on Software Development and Deployment.

In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.

In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
Application Source Code Development, Deployment, and Distribution.

Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
License or Commercial License applicable to the source code files in question.

Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
this module of application code or configuration and driver data.

	https://msobkow.github.io/mark-stephen-sobkows-licenses/
	file:sample-giai-v1_1-ethical-development-license.txt
	file:sample-giai-v1_1-ethical-deployment-license.txt
	file:sample-giai-v1_1-ethical-distribution-license.txt
	file:sample-giai-v1_1-transferrable-ethical-license.txt

but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
only examples of what permissions the Commercial Licenses grant.

You may obtain a copy of the Open Source Licenses supported at:

	http://gnu.org/

Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
and limitations under the Licenses.

If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
Sobkow for a commercial license at mark.sobkow@gmail.com.

SPDX-License-Identifier: GPL-3.0-or-later
SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
