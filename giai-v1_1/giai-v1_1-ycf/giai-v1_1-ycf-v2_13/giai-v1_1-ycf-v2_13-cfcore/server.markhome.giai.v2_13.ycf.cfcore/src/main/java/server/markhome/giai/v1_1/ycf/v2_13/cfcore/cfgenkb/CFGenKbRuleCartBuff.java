/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfcore - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Code Fractal Core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mailto:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License (see samples for details about what capabilties each Commercial License grants.) This GiAI 1.1 Yorkton Code Fractal 2.13 Business
 *	Application Model project is licensed under the GiAI Ethical General Public License, Version 1.1 or later, or under a GiAI Ethical Commercial License purchased from Mark
 *	Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal requirements for your product and tool development plans, arranging
 *	payment using Canadian legal currency transfer facilities, and receiving your customized Commercial License granting permission to extend and enhance the licensed code.
 *	The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI Yorkton Code Fractal Code Fractal Core is an "ethical" project because all of the source code requires that users, developers, integrators, or distributors
 *	of any kind rely on from this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually
 *	through Canadian Charter of Rights cases. The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations,
 *	it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political
 *	and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public. These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is
 *	that the GiAI Ethical license DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian
 *	Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada.
 *
 *	Period. No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI Yorkton Code Fractal Code Fractal Core are licensed under Ethical GPL terms, only civilized nations that respect human rights as described by
 *	the Canadian Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the core GiAI technology. If your nation is guilty of war crimes, genocide,
 *	invading other nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the
 *	pursuit of a happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic
 *	Human Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation violates fundamental human rights as described above. An Ethical Development License
 *	grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the business environment of the client,
 *	but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only direct employees of the organization may even use the
 *	resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted the
 *	right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any organizational
 *	or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally granted the
 *	right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally granted the
 *	rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of service provisioning,
 *	divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization, the terms of the license
 *	have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URLs.  You should also have received samples of the various GiAI licenses with this module of application code or configuration
 *	and driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *		https://github.com/msobkow/server.markhome.giai/blob/main/giai-v1_1-ethical-general-public-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/giai-v1_1-ethical-library-general-public-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/sample-giai-v1_1-ethical-development-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/sample-giai-v1_1-ethical-deployment-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/sample-giai-v1_1-ethical-distribution-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/sample-giai-v1_1-transferrable-ethical-license.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mailto:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-giai-v1_1-ethical-general-public-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.v2_13.cfcore;

import java.lang.reflect.*;
import java.io.*;
import java.math.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;

public class CFGenKbRuleCartBuff
{
	public final static String CLASS_CODE = "a925";
	public static final long TENANTID_INIT_VALUE = 0L;
	public static final long ID_INIT_VALUE = 0L;
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final long TENANTID_MIN_VALUE = 0L;
	public static final long ID_MIN_VALUE = 0L;
	protected long requiredTenantId;
	protected long requiredId;
	protected String requiredName;
	protected String optionalDescr;
	protected String optionalRevisionString;
	protected int requiredRevision;
	public CFGenKbRuleCartBuff() {
		requiredTenantId = CFGenKbRuleCartBuff.TENANTID_INIT_VALUE;
		requiredId = CFGenKbRuleCartBuff.ID_INIT_VALUE;
		requiredName = new String( CFGenKbRuleCartBuff.NAME_INIT_VALUE );
		optionalDescr = null;
		optionalRevisionString = null;
	}

	public String getClassCode() {
		return( CLASS_CODE );
	}

	public long getRequiredTenantId() {
		return( requiredTenantId );
	}

	public void setRequiredTenantId( long value ) {
		if( value < CFGenKbRuleCartBuff.TENANTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setRequiredTenantId",
				1,
				"value",
				value,
				CFGenKbRuleCartBuff.TENANTID_MIN_VALUE );
		}
		requiredTenantId = value;
	}

	public long getRequiredId() {
		return( requiredId );
	}

	public void setRequiredId( long value ) {
		if( value < CFGenKbRuleCartBuff.ID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setRequiredId",
				1,
				"value",
				value,
				CFGenKbRuleCartBuff.ID_MIN_VALUE );
		}
		requiredId = value;
	}

	public String getRequiredName() {
		return( requiredName );
	}

	public void setRequiredName( String value ) {
		if( value == null ) {
			throw new CFLibNullArgumentException( getClass(),
				"setRequiredName",
				1,
				"value" );
		}
		if( value.length() > 127 ) {
			throw new CFLibArgumentOverflowException( getClass(),
				"setRequiredName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredName = value;
	}

	public String getOptionalDescr() {
		return( optionalDescr );
	}

	public void setOptionalDescr( String value ) {
		if( value == null ) {
			optionalDescr = null;
		}
		else if( value.length() > 255 ) {
			throw new CFLibArgumentOverflowException( getClass(),
				"setOptionalDescr",
				1,
				"value.length()",
				value.length(),
				255 );
		}
		else {
			optionalDescr = value;
		}
	}

	public String getOptionalRevisionString() {
		return( optionalRevisionString );
	}

	public void setOptionalRevisionString( String value ) {
		if( value == null ) {
			optionalRevisionString = null;
		}
		else if( value.length() > 255 ) {
			throw new CFLibArgumentOverflowException( getClass(),
				"setOptionalRevisionString",
				1,
				"value.length()",
				value.length(),
				255 );
		}
		else {
			optionalRevisionString = value;
		}
	}

	public int getRequiredRevision() {
		return( requiredRevision );
	}

	public void setRequiredRevision( int value ) {
		requiredRevision = value;
	}

	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof CFGenKbRuleCartBuff ) {
			CFGenKbRuleCartBuff rhs = (CFGenKbRuleCartBuff)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
				return( false );
			}
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					if( ! getOptionalDescr().equals( rhs.getOptionalDescr() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( false );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					if( ! getOptionalRevisionString().equals( rhs.getOptionalRevisionString() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof CFGenKbRuleCartPKey ) {
			CFGenKbRuleCartPKey rhs = (CFGenKbRuleCartPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof CFGenKbRuleCartByTenantIdxKey ) {
			CFGenKbRuleCartByTenantIdxKey rhs = (CFGenKbRuleCartByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof CFGenKbRuleCartByNameIdxKey ) {
			CFGenKbRuleCartByNameIdxKey rhs = (CFGenKbRuleCartByNameIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
				return( false );
			}
			return( true );
		}
		else {
			boolean retval = super.equals( obj );
			return( retval );
		}
	}

	public int hashCode() {
		int hashCode = 0;
		hashCode = hashCode + (int)( getRequiredTenantId() );
		hashCode = hashCode + (int)( getRequiredId() );
		if( getRequiredName() != null ) {
			hashCode = hashCode + getRequiredName().hashCode();
		}
		if( getOptionalDescr() != null ) {
			hashCode = hashCode + getOptionalDescr().hashCode();
		}
		if( getOptionalRevisionString() != null ) {
			hashCode = hashCode + getOptionalRevisionString().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	public int compareTo( Object obj ) {
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof CFGenKbRuleCartBuff ) {
			CFGenKbRuleCartBuff rhs = (CFGenKbRuleCartBuff)obj;
			int retval = 0;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			{
				int cmp = getRequiredName().compareTo( rhs.getRequiredName() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					int cmp = getOptionalDescr().compareTo( rhs.getOptionalDescr() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					int cmp = getOptionalRevisionString().compareTo( rhs.getOptionalRevisionString() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof CFGenKbRuleCartPKey ) {
			CFGenKbRuleCartPKey rhs = (CFGenKbRuleCartPKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof CFGenKbRuleCartByTenantIdxKey ) {
			CFGenKbRuleCartByTenantIdxKey rhs = (CFGenKbRuleCartByTenantIdxKey)obj;

			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof CFGenKbRuleCartByNameIdxKey ) {
			CFGenKbRuleCartByNameIdxKey rhs = (CFGenKbRuleCartByNameIdxKey)obj;

			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			{
				int cmp = getRequiredName().compareTo( rhs.getRequiredName() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}			return( 0 );
		}
		else {
			throw new CFLibUnsupportedClassException( getClass(),
				"compareTo",
				"obj",
				obj,
				null );
		}
	}

	public void set( CFGenKbRuleCartBuff src ) {
		setRuleCartBuff( src );
	}

	public void setRuleCartBuff( CFGenKbRuleCartBuff src ) {
		setRequiredTenantId( src.getRequiredTenantId() );
		setRequiredId( src.getRequiredId() );
		setRequiredName( src.getRequiredName() );
		setOptionalDescr( src.getOptionalDescr() );
		setOptionalRevisionString( src.getOptionalRevisionString() );
		setRequiredRevision( src.getRequiredRevision() );
	}
}
