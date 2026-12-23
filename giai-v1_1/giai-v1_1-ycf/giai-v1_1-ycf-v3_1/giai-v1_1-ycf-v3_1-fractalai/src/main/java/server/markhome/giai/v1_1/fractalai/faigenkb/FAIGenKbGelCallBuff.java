/*
 *	server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI 1.1 Yorkton Code Fractal 3.1 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients. Otherwise, this is a refactoring of the 2.13 code base.
 *	When this version runs successfully and is ready to take over, the old 2.13 code base will be decommissioned.
 *
 *	The initial refactoring and rework of the old CFCore code sees it becoming the fractalai module, with all of the member classes predictably using "FAI" in their
 *	names to distinguish themselves from other code modules when in use by programmers and system implementations base on the new services available.  Only the essence
 *	of CFCore will remain in the logic of how Contexts are constructed in nested call stacks of ScopeDef references and relies on the combination of the name, the table
 *	interface of the current GenDef, and the table interface of the scoping ScopeDef to search for matching invocation candidates during processing of the system.  This
 *	core code will see a bit of modification with the use of an "expects" feature for the GenItem implementations that specify what kind of GenRule is expected by the item
 *	and how to process that particular type of GenItem when encountered.  This in turn will be used to implement a revisioning of the "switch" operative that filters the
 *	candidates found by the possible supported expects clauses, complaining if none of the expects clauses matches the data, and using the expects handler for that
 *	category of information to process the expansion of the switch operative. As the expansion is itself a compiled GelItem or GelItemSequence, it can implement whatever
 *	logic you like. I'm thinking of a highly specialized type of switch statement in the future GEL syntax:
 *
 *		switch Verb case ValueOrNameOfVerbToEvaluate minconfidence m maxcondidence x VerbToFire [case ...] [default VerbToFire]
 *
 *	Similarly, the other common GEL expansion constructs will be enhanced with confidence evaluation:
 *
 *		reference minconfidence m maxconfidence x EvalReferenceVerb nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 EvalReferenceVerb2 [default EvalReferenceVerbDefault]
 *
 *	Generally embedded confidence specifications on individual rules will evaluate the confidence of the current GenDef as specified by the confidence evaluation
 *	specifications for the GenDef in the system. If there is a confidence calculation specified for the rule itself, that value is considered when deciding which
 *	case(s) to fire, and if not, the default confidence calculations for the GenDef's Oid are evaluated to decide which case(s) to fire. Note that at least one of
 *	minconfidence and maxconfidence must be specified in all cases, that minconfidence must be less than or equal to maxconfidence, and that the system groups the
 *	confidence cases by minconfidence, sub-sorted by maxconfidence, and evaluates any qualified expansion firings in that sequence of operation. There is no longer
 *	going to be a presumption of only firing one expansion in response to a rule being triggered.  Personally, I think this is the most powerful Guided Intelligence
 *	Architecture Implementation feature to ever be added since the concept of CFCore was initially proven viable, and, once suitably tuned, highly performant.
 *
 *		minconfidence m maxconfidence x VerbToFire nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 VerbToFire2 [default VerbToFireDefault]
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services is an "ethical" project because all of the source code requires that users, developers,
 *	integrators, or distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme
 *	Court of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make
 *	political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the
 *	GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights.
 *	Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb;

import java.lang.reflect.*;
import java.io.*;
import java.math.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;

public class CFGenKbGelCallBuff
	extends CFGenKbGelInstructionBuff
	implements Comparable<Object>,
		Serializable
{
	public final static String CLASS_CODE = "a91c";
	public static final long TENANTID_INIT_VALUE = 0L;
	public static final long GELCACHEID_INIT_VALUE = 0L;
	public static final long GELINSTID_INIT_VALUE = 0L;
	public static final long SEQINSTTENANTID_INIT_VALUE = 0L;
	public static final long SEQINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long SEQINSTID_INIT_VALUE = 0L;
	public static final long CALLINSTTENANTID_INIT_VALUE = 0L;
	public static final long CALLINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long CALLINSTID_INIT_VALUE = 0L;
	public static final long PREVINSTTENANTID_INIT_VALUE = 0L;
	public static final long PREVINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long PREVINSTGELINSTID_INIT_VALUE = 0L;
	public static final long NEXTINSTTENANTID_INIT_VALUE = 0L;
	public static final long NEXTINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long NEXTINSTGELINSTID_INIT_VALUE = 0L;
	public static final long TENANTID_MIN_VALUE = 0L;
	public static final long GELCACHEID_MIN_VALUE = 0L;
	public static final long GELINSTID_MIN_VALUE = 0L;
	public static final long SEQINSTTENANTID_MIN_VALUE = 0L;
	public static final long SEQINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long SEQINSTID_MIN_VALUE = 0L;
	public static final long CALLINSTTENANTID_MIN_VALUE = 0L;
	public static final long CALLINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long CALLINSTID_MIN_VALUE = 0L;
	public static final long PREVINSTTENANTID_MIN_VALUE = 0L;
	public static final long PREVINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long PREVINSTGELINSTID_MIN_VALUE = 0L;
	public static final long NEXTINSTTENANTID_MIN_VALUE = 0L;
	public static final long NEXTINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long NEXTINSTGELINSTID_MIN_VALUE = 0L;
	protected Long optionalSeqInstTenantId;
	protected Long optionalSeqInstGelCacheId;
	protected Long optionalSeqInstId;
	protected Long optionalCallInstTenantId;
	protected Long optionalCallInstGelCacheId;
	protected Long optionalCallInstId;
	protected Long optionalPrevInstTenantId;
	protected Long optionalPrevInstGelCacheId;
	protected Long optionalPrevInstGelInstId;
	protected Long optionalNextInstTenantId;
	protected Long optionalNextInstGelCacheId;
	protected Long optionalNextInstGelInstId;
	public CFGenKbGelCallBuff() {
		super();
		optionalSeqInstTenantId = null;
		optionalSeqInstGelCacheId = null;
		optionalSeqInstId = null;
		optionalCallInstTenantId = null;
		optionalCallInstGelCacheId = null;
		optionalCallInstId = null;
		optionalPrevInstTenantId = null;
		optionalPrevInstGelCacheId = null;
		optionalPrevInstGelInstId = null;
		optionalNextInstTenantId = null;
		optionalNextInstGelCacheId = null;
		optionalNextInstGelInstId = null;
	}

	public String getClassCode() {
		return( CLASS_CODE );
	}

	public Long getOptionalSeqInstTenantId() {
		return( optionalSeqInstTenantId );
	}

	public void setOptionalSeqInstTenantId( Long value ) {
		if( value == null ) {
			optionalSeqInstTenantId = null;
		}
		else if( value < CFGenKbGelCallBuff.SEQINSTTENANTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalSeqInstTenantId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.SEQINSTTENANTID_MIN_VALUE );
		}
		else {
			optionalSeqInstTenantId = value;
		}
	}

	public Long getOptionalSeqInstGelCacheId() {
		return( optionalSeqInstGelCacheId );
	}

	public void setOptionalSeqInstGelCacheId( Long value ) {
		if( value == null ) {
			optionalSeqInstGelCacheId = null;
		}
		else if( value < CFGenKbGelCallBuff.SEQINSTGELCACHEID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalSeqInstGelCacheId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.SEQINSTGELCACHEID_MIN_VALUE );
		}
		else {
			optionalSeqInstGelCacheId = value;
		}
	}

	public Long getOptionalSeqInstId() {
		return( optionalSeqInstId );
	}

	public void setOptionalSeqInstId( Long value ) {
		if( value == null ) {
			optionalSeqInstId = null;
		}
		else if( value < CFGenKbGelCallBuff.SEQINSTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalSeqInstId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.SEQINSTID_MIN_VALUE );
		}
		else {
			optionalSeqInstId = value;
		}
	}

	public Long getOptionalCallInstTenantId() {
		return( optionalCallInstTenantId );
	}

	public void setOptionalCallInstTenantId( Long value ) {
		if( value == null ) {
			optionalCallInstTenantId = null;
		}
		else if( value < CFGenKbGelCallBuff.CALLINSTTENANTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalCallInstTenantId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.CALLINSTTENANTID_MIN_VALUE );
		}
		else {
			optionalCallInstTenantId = value;
		}
	}

	public Long getOptionalCallInstGelCacheId() {
		return( optionalCallInstGelCacheId );
	}

	public void setOptionalCallInstGelCacheId( Long value ) {
		if( value == null ) {
			optionalCallInstGelCacheId = null;
		}
		else if( value < CFGenKbGelCallBuff.CALLINSTGELCACHEID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalCallInstGelCacheId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.CALLINSTGELCACHEID_MIN_VALUE );
		}
		else {
			optionalCallInstGelCacheId = value;
		}
	}

	public Long getOptionalCallInstId() {
		return( optionalCallInstId );
	}

	public void setOptionalCallInstId( Long value ) {
		if( value == null ) {
			optionalCallInstId = null;
		}
		else if( value < CFGenKbGelCallBuff.CALLINSTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalCallInstId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.CALLINSTID_MIN_VALUE );
		}
		else {
			optionalCallInstId = value;
		}
	}

	public Long getOptionalPrevInstTenantId() {
		return( optionalPrevInstTenantId );
	}

	public void setOptionalPrevInstTenantId( Long value ) {
		if( value == null ) {
			optionalPrevInstTenantId = null;
		}
		else if( value < CFGenKbGelCallBuff.PREVINSTTENANTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalPrevInstTenantId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.PREVINSTTENANTID_MIN_VALUE );
		}
		else {
			optionalPrevInstTenantId = value;
		}
	}

	public Long getOptionalPrevInstGelCacheId() {
		return( optionalPrevInstGelCacheId );
	}

	public void setOptionalPrevInstGelCacheId( Long value ) {
		if( value == null ) {
			optionalPrevInstGelCacheId = null;
		}
		else if( value < CFGenKbGelCallBuff.PREVINSTGELCACHEID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalPrevInstGelCacheId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.PREVINSTGELCACHEID_MIN_VALUE );
		}
		else {
			optionalPrevInstGelCacheId = value;
		}
	}

	public Long getOptionalPrevInstGelInstId() {
		return( optionalPrevInstGelInstId );
	}

	public void setOptionalPrevInstGelInstId( Long value ) {
		if( value == null ) {
			optionalPrevInstGelInstId = null;
		}
		else if( value < CFGenKbGelCallBuff.PREVINSTGELINSTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalPrevInstGelInstId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.PREVINSTGELINSTID_MIN_VALUE );
		}
		else {
			optionalPrevInstGelInstId = value;
		}
	}

	public Long getOptionalNextInstTenantId() {
		return( optionalNextInstTenantId );
	}

	public void setOptionalNextInstTenantId( Long value ) {
		if( value == null ) {
			optionalNextInstTenantId = null;
		}
		else if( value < CFGenKbGelCallBuff.NEXTINSTTENANTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalNextInstTenantId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.NEXTINSTTENANTID_MIN_VALUE );
		}
		else {
			optionalNextInstTenantId = value;
		}
	}

	public Long getOptionalNextInstGelCacheId() {
		return( optionalNextInstGelCacheId );
	}

	public void setOptionalNextInstGelCacheId( Long value ) {
		if( value == null ) {
			optionalNextInstGelCacheId = null;
		}
		else if( value < CFGenKbGelCallBuff.NEXTINSTGELCACHEID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalNextInstGelCacheId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.NEXTINSTGELCACHEID_MIN_VALUE );
		}
		else {
			optionalNextInstGelCacheId = value;
		}
	}

	public Long getOptionalNextInstGelInstId() {
		return( optionalNextInstGelInstId );
	}

	public void setOptionalNextInstGelInstId( Long value ) {
		if( value == null ) {
			optionalNextInstGelInstId = null;
		}
		else if( value < CFGenKbGelCallBuff.NEXTINSTGELINSTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalNextInstGelInstId",
				1,
				"value",
				value,
				CFGenKbGelCallBuff.NEXTINSTGELINSTID_MIN_VALUE );
		}
		else {
			optionalNextInstGelInstId = value;
		}
	}

	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof CFGenKbGelCallBuff ) {
			CFGenKbGelCallBuff rhs = (CFGenKbGelCallBuff)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					if( ! getOptionalSeqInstTenantId().equals( rhs.getOptionalSeqInstTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					if( ! getOptionalSeqInstGelCacheId().equals( rhs.getOptionalSeqInstGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				if( rhs.getOptionalSeqInstId() != null ) {
					if( ! getOptionalSeqInstId().equals( rhs.getOptionalSeqInstId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					if( ! getOptionalCallInstTenantId().equals( rhs.getOptionalCallInstTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					if( ! getOptionalCallInstGelCacheId().equals( rhs.getOptionalCallInstGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstId() != null ) {
				if( rhs.getOptionalCallInstId() != null ) {
					if( ! getOptionalCallInstId().equals( rhs.getOptionalCallInstId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					if( ! getOptionalPrevInstTenantId().equals( rhs.getOptionalPrevInstTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					if( ! getOptionalPrevInstGelCacheId().equals( rhs.getOptionalPrevInstGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					if( ! getOptionalPrevInstGelInstId().equals( rhs.getOptionalPrevInstGelInstId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					if( ! getOptionalNextInstTenantId().equals( rhs.getOptionalNextInstTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					if( ! getOptionalNextInstGelCacheId().equals( rhs.getOptionalNextInstGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					if( ! getOptionalNextInstGelInstId().equals( rhs.getOptionalNextInstGelInstId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof CFGenKbGelInstructionPKey ) {
			CFGenKbGelInstructionPKey rhs = (CFGenKbGelInstructionPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof CFGenKbGelCallByCacheIdxKey ) {
			CFGenKbGelCallByCacheIdxKey rhs = (CFGenKbGelCallByCacheIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof CFGenKbGelCallBySeqIdxKey ) {
			CFGenKbGelCallBySeqIdxKey rhs = (CFGenKbGelCallBySeqIdxKey)obj;
			if( getOptionalSeqInstTenantId() != null ) {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					if( ! getOptionalSeqInstTenantId().equals( rhs.getOptionalSeqInstTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					if( ! getOptionalSeqInstGelCacheId().equals( rhs.getOptionalSeqInstGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				if( rhs.getOptionalSeqInstId() != null ) {
					if( ! getOptionalSeqInstId().equals( rhs.getOptionalSeqInstId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof CFGenKbGelCallByCallInstIdxKey ) {
			CFGenKbGelCallByCallInstIdxKey rhs = (CFGenKbGelCallByCallInstIdxKey)obj;
			if( getOptionalCallInstTenantId() != null ) {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					if( ! getOptionalCallInstTenantId().equals( rhs.getOptionalCallInstTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					if( ! getOptionalCallInstGelCacheId().equals( rhs.getOptionalCallInstGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalCallInstId() != null ) {
				if( rhs.getOptionalCallInstId() != null ) {
					if( ! getOptionalCallInstId().equals( rhs.getOptionalCallInstId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof CFGenKbGelCallByPrevInstIdxKey ) {
			CFGenKbGelCallByPrevInstIdxKey rhs = (CFGenKbGelCallByPrevInstIdxKey)obj;
			if( getOptionalPrevInstTenantId() != null ) {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					if( ! getOptionalPrevInstTenantId().equals( rhs.getOptionalPrevInstTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					if( ! getOptionalPrevInstGelCacheId().equals( rhs.getOptionalPrevInstGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					if( ! getOptionalPrevInstGelInstId().equals( rhs.getOptionalPrevInstGelInstId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof CFGenKbGelCallByNextInstIdxKey ) {
			CFGenKbGelCallByNextInstIdxKey rhs = (CFGenKbGelCallByNextInstIdxKey)obj;
			if( getOptionalNextInstTenantId() != null ) {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					if( ! getOptionalNextInstTenantId().equals( rhs.getOptionalNextInstTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					if( ! getOptionalNextInstGelCacheId().equals( rhs.getOptionalNextInstGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					if( ! getOptionalNextInstGelInstId().equals( rhs.getOptionalNextInstGelInstId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			boolean retval = super.equals( obj );
			return( retval );
		}
	}

	public int hashCode() {
		int hashCode = super.hashCode();
		if( getOptionalSeqInstTenantId() != null ) {
			hashCode = hashCode + getOptionalSeqInstTenantId().hashCode();
		}
		if( getOptionalSeqInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalSeqInstGelCacheId().hashCode();
		}
		if( getOptionalSeqInstId() != null ) {
			hashCode = hashCode + getOptionalSeqInstId().hashCode();
		}
		if( getOptionalCallInstTenantId() != null ) {
			hashCode = hashCode + getOptionalCallInstTenantId().hashCode();
		}
		if( getOptionalCallInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalCallInstGelCacheId().hashCode();
		}
		if( getOptionalCallInstId() != null ) {
			hashCode = hashCode + getOptionalCallInstId().hashCode();
		}
		if( getOptionalPrevInstTenantId() != null ) {
			hashCode = hashCode + getOptionalPrevInstTenantId().hashCode();
		}
		if( getOptionalPrevInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalPrevInstGelCacheId().hashCode();
		}
		if( getOptionalPrevInstGelInstId() != null ) {
			hashCode = hashCode + getOptionalPrevInstGelInstId().hashCode();
		}
		if( getOptionalNextInstTenantId() != null ) {
			hashCode = hashCode + getOptionalNextInstTenantId().hashCode();
		}
		if( getOptionalNextInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalNextInstGelCacheId().hashCode();
		}
		if( getOptionalNextInstGelInstId() != null ) {
			hashCode = hashCode + getOptionalNextInstGelInstId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	public int compareTo( Object obj ) {
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof CFGenKbGelCallBuff ) {
			CFGenKbGelCallBuff rhs = (CFGenKbGelCallBuff)obj;
			int retval = super.compareTo( rhs );
			if( retval != 0 ) {
				return( retval );
			}
			if( getOptionalSeqInstTenantId() != null ) {
				Long lhsSeqInstTenantId = getOptionalSeqInstTenantId();
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					Long rhsSeqInstTenantId = rhs.getOptionalSeqInstTenantId();
					int cmp = lhsSeqInstTenantId.compareTo( rhsSeqInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				Long lhsSeqInstGelCacheId = getOptionalSeqInstGelCacheId();
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					Long rhsSeqInstGelCacheId = rhs.getOptionalSeqInstGelCacheId();
					int cmp = lhsSeqInstGelCacheId.compareTo( rhsSeqInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				Long lhsSeqInstId = getOptionalSeqInstId();
				if( rhs.getOptionalSeqInstId() != null ) {
					Long rhsSeqInstId = rhs.getOptionalSeqInstId();
					int cmp = lhsSeqInstId.compareTo( rhsSeqInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstTenantId() != null ) {
				Long lhsCallInstTenantId = getOptionalCallInstTenantId();
				if( rhs.getOptionalCallInstTenantId() != null ) {
					Long rhsCallInstTenantId = rhs.getOptionalCallInstTenantId();
					int cmp = lhsCallInstTenantId.compareTo( rhsCallInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				Long lhsCallInstGelCacheId = getOptionalCallInstGelCacheId();
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					Long rhsCallInstGelCacheId = rhs.getOptionalCallInstGelCacheId();
					int cmp = lhsCallInstGelCacheId.compareTo( rhsCallInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstId() != null ) {
				Long lhsCallInstId = getOptionalCallInstId();
				if( rhs.getOptionalCallInstId() != null ) {
					Long rhsCallInstId = rhs.getOptionalCallInstId();
					int cmp = lhsCallInstId.compareTo( rhsCallInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstTenantId() != null ) {
				Long lhsPrevInstTenantId = getOptionalPrevInstTenantId();
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					Long rhsPrevInstTenantId = rhs.getOptionalPrevInstTenantId();
					int cmp = lhsPrevInstTenantId.compareTo( rhsPrevInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				Long lhsPrevInstGelCacheId = getOptionalPrevInstGelCacheId();
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					Long rhsPrevInstGelCacheId = rhs.getOptionalPrevInstGelCacheId();
					int cmp = lhsPrevInstGelCacheId.compareTo( rhsPrevInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				Long lhsPrevInstGelInstId = getOptionalPrevInstGelInstId();
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					Long rhsPrevInstGelInstId = rhs.getOptionalPrevInstGelInstId();
					int cmp = lhsPrevInstGelInstId.compareTo( rhsPrevInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstTenantId() != null ) {
				Long lhsNextInstTenantId = getOptionalNextInstTenantId();
				if( rhs.getOptionalNextInstTenantId() != null ) {
					Long rhsNextInstTenantId = rhs.getOptionalNextInstTenantId();
					int cmp = lhsNextInstTenantId.compareTo( rhsNextInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				Long lhsNextInstGelCacheId = getOptionalNextInstGelCacheId();
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					Long rhsNextInstGelCacheId = rhs.getOptionalNextInstGelCacheId();
					int cmp = lhsNextInstGelCacheId.compareTo( rhsNextInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				Long lhsNextInstGelInstId = getOptionalNextInstGelInstId();
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					Long rhsNextInstGelInstId = rhs.getOptionalNextInstGelInstId();
					int cmp = lhsNextInstGelInstId.compareTo( rhsNextInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof CFGenKbGelInstructionPKey ) {
			CFGenKbGelInstructionPKey rhs = (CFGenKbGelInstructionPKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof CFGenKbGelCallByCacheIdxKey ) {
			CFGenKbGelCallByCacheIdxKey rhs = (CFGenKbGelCallByCacheIdxKey)obj;

			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof CFGenKbGelCallBySeqIdxKey ) {
			CFGenKbGelCallBySeqIdxKey rhs = (CFGenKbGelCallBySeqIdxKey)obj;

			if( getOptionalSeqInstTenantId() != null ) {
				Long lhsSeqInstTenantId = getOptionalSeqInstTenantId();
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					Long rhsSeqInstTenantId = rhs.getOptionalSeqInstTenantId();
					int cmp = lhsSeqInstTenantId.compareTo( rhsSeqInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstGelCacheId() != null ) {
				Long lhsSeqInstGelCacheId = getOptionalSeqInstGelCacheId();
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					Long rhsSeqInstGelCacheId = rhs.getOptionalSeqInstGelCacheId();
					int cmp = lhsSeqInstGelCacheId.compareTo( rhsSeqInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSeqInstId() != null ) {
				Long lhsSeqInstId = getOptionalSeqInstId();
				if( rhs.getOptionalSeqInstId() != null ) {
					Long rhsSeqInstId = rhs.getOptionalSeqInstId();
					int cmp = lhsSeqInstId.compareTo( rhsSeqInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSeqInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof CFGenKbGelCallByCallInstIdxKey ) {
			CFGenKbGelCallByCallInstIdxKey rhs = (CFGenKbGelCallByCallInstIdxKey)obj;

			if( getOptionalCallInstTenantId() != null ) {
				Long lhsCallInstTenantId = getOptionalCallInstTenantId();
				if( rhs.getOptionalCallInstTenantId() != null ) {
					Long rhsCallInstTenantId = rhs.getOptionalCallInstTenantId();
					int cmp = lhsCallInstTenantId.compareTo( rhsCallInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstGelCacheId() != null ) {
				Long lhsCallInstGelCacheId = getOptionalCallInstGelCacheId();
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					Long rhsCallInstGelCacheId = rhs.getOptionalCallInstGelCacheId();
					int cmp = lhsCallInstGelCacheId.compareTo( rhsCallInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalCallInstId() != null ) {
				Long lhsCallInstId = getOptionalCallInstId();
				if( rhs.getOptionalCallInstId() != null ) {
					Long rhsCallInstId = rhs.getOptionalCallInstId();
					int cmp = lhsCallInstId.compareTo( rhsCallInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalCallInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof CFGenKbGelCallByPrevInstIdxKey ) {
			CFGenKbGelCallByPrevInstIdxKey rhs = (CFGenKbGelCallByPrevInstIdxKey)obj;

			if( getOptionalPrevInstTenantId() != null ) {
				Long lhsPrevInstTenantId = getOptionalPrevInstTenantId();
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					Long rhsPrevInstTenantId = rhs.getOptionalPrevInstTenantId();
					int cmp = lhsPrevInstTenantId.compareTo( rhsPrevInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelCacheId() != null ) {
				Long lhsPrevInstGelCacheId = getOptionalPrevInstGelCacheId();
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					Long rhsPrevInstGelCacheId = rhs.getOptionalPrevInstGelCacheId();
					int cmp = lhsPrevInstGelCacheId.compareTo( rhsPrevInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalPrevInstGelInstId() != null ) {
				Long lhsPrevInstGelInstId = getOptionalPrevInstGelInstId();
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					Long rhsPrevInstGelInstId = rhs.getOptionalPrevInstGelInstId();
					int cmp = lhsPrevInstGelInstId.compareTo( rhsPrevInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPrevInstGelInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof CFGenKbGelCallByNextInstIdxKey ) {
			CFGenKbGelCallByNextInstIdxKey rhs = (CFGenKbGelCallByNextInstIdxKey)obj;

			if( getOptionalNextInstTenantId() != null ) {
				Long lhsNextInstTenantId = getOptionalNextInstTenantId();
				if( rhs.getOptionalNextInstTenantId() != null ) {
					Long rhsNextInstTenantId = rhs.getOptionalNextInstTenantId();
					int cmp = lhsNextInstTenantId.compareTo( rhsNextInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelCacheId() != null ) {
				Long lhsNextInstGelCacheId = getOptionalNextInstGelCacheId();
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					Long rhsNextInstGelCacheId = rhs.getOptionalNextInstGelCacheId();
					int cmp = lhsNextInstGelCacheId.compareTo( rhsNextInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalNextInstGelInstId() != null ) {
				Long lhsNextInstGelInstId = getOptionalNextInstGelInstId();
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					Long rhsNextInstGelInstId = rhs.getOptionalNextInstGelInstId();
					int cmp = lhsNextInstGelInstId.compareTo( rhsNextInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNextInstGelInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else {
			int retval = super.compareTo( obj );
			return( retval );
		}
	}

	public void set( CFGenKbGelInstructionBuff src ) {
		if( src instanceof CFGenKbGelCallBuff ) {
			setGelCallBuff( (CFGenKbGelCallBuff)src );
		}
		else {
			throw new CFLibUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"CFGenKbGelCallBuff" );
		}
	}

	public void setGelCallBuff( CFGenKbGelCallBuff src ) {
		super.setGelInstructionBuff( src );
		setOptionalSeqInstTenantId( src.getOptionalSeqInstTenantId() );
		setOptionalSeqInstGelCacheId( src.getOptionalSeqInstGelCacheId() );
		setOptionalSeqInstId( src.getOptionalSeqInstId() );
		setOptionalCallInstTenantId( src.getOptionalCallInstTenantId() );
		setOptionalCallInstGelCacheId( src.getOptionalCallInstGelCacheId() );
		setOptionalCallInstId( src.getOptionalCallInstId() );
		setOptionalPrevInstTenantId( src.getOptionalPrevInstTenantId() );
		setOptionalPrevInstGelCacheId( src.getOptionalPrevInstGelCacheId() );
		setOptionalPrevInstGelInstId( src.getOptionalPrevInstGelInstId() );
		setOptionalNextInstTenantId( src.getOptionalNextInstTenantId() );
		setOptionalNextInstGelCacheId( src.getOptionalNextInstGelCacheId() );
		setOptionalNextInstGelInstId( src.getOptionalNextInstGelInstId() );
	}
}fcgenkb;
