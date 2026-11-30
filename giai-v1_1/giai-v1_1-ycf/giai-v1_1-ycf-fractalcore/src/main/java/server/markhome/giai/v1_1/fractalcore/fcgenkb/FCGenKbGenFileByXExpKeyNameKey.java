/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkb;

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

public class CFGenKbGenFileByXExpKeyNameKey
	implements Comparable<Object>,
		Serializable
{
	protected Long optionalExpansionKeyNameTenantId;
	protected Long optionalExpansionKeyNameGelCacheId;
	protected Long optionalExpansionKeyNameGelId;
	public CFGenKbGenFileByXExpKeyNameKey() {
		optionalExpansionKeyNameTenantId = null;
		optionalExpansionKeyNameGelCacheId = null;
		optionalExpansionKeyNameGelId = null;
	}

	public Long getOptionalExpansionKeyNameTenantId() {
		return( optionalExpansionKeyNameTenantId );
	}

	public void setOptionalExpansionKeyNameTenantId( Long value ) {
		if( value == null ) {
			optionalExpansionKeyNameTenantId = null;
		}
		else if( value < CFGenKbGenFileBuff.EXPANSIONKEYNAMETENANTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalExpansionKeyNameTenantId",
				1,
				"value",
				value,
				CFGenKbGenFileBuff.EXPANSIONKEYNAMETENANTID_MIN_VALUE );
		}
		else {
			optionalExpansionKeyNameTenantId = value;
		}
	}

	public Long getOptionalExpansionKeyNameGelCacheId() {
		return( optionalExpansionKeyNameGelCacheId );
	}

	public void setOptionalExpansionKeyNameGelCacheId( Long value ) {
		if( value == null ) {
			optionalExpansionKeyNameGelCacheId = null;
		}
		else if( value < CFGenKbGenFileBuff.EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalExpansionKeyNameGelCacheId",
				1,
				"value",
				value,
				CFGenKbGenFileBuff.EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE );
		}
		else {
			optionalExpansionKeyNameGelCacheId = value;
		}
	}

	public Long getOptionalExpansionKeyNameGelId() {
		return( optionalExpansionKeyNameGelId );
	}

	public void setOptionalExpansionKeyNameGelId( Long value ) {
		if( value == null ) {
			optionalExpansionKeyNameGelId = null;
		}
		else if( value < CFGenKbGenFileBuff.EXPANSIONKEYNAMEGELID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalExpansionKeyNameGelId",
				1,
				"value",
				value,
				CFGenKbGenFileBuff.EXPANSIONKEYNAMEGELID_MIN_VALUE );
		}
		else {
			optionalExpansionKeyNameGelId = value;
		}
	}

	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof CFGenKbGenFileByXExpKeyNameKey ) {
			CFGenKbGenFileByXExpKeyNameKey rhs = (CFGenKbGenFileByXExpKeyNameKey)obj;
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof CFGenKbGenFileBuff ) {
			CFGenKbGenFileBuff rhs = (CFGenKbGenFileBuff)obj;
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			return( false );
		}
	}

	public int hashCode() {
		int hashCode = 0;
		if( getOptionalExpansionKeyNameTenantId() != null ) {
			hashCode = hashCode + getOptionalExpansionKeyNameTenantId().hashCode();
		}
		if( getOptionalExpansionKeyNameGelCacheId() != null ) {
			hashCode = hashCode + getOptionalExpansionKeyNameGelCacheId().hashCode();
		}
		if( getOptionalExpansionKeyNameGelId() != null ) {
			hashCode = hashCode + getOptionalExpansionKeyNameGelId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	public int compareTo( Object obj ) {
		if( obj == null ) {
			return( 1 );
		}
		else if( obj instanceof CFGenKbGenFileByXExpKeyNameKey ) {
			CFGenKbGenFileByXExpKeyNameKey rhs = (CFGenKbGenFileByXExpKeyNameKey)obj;
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					int cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					int cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					int cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof CFGenKbGenFileBuff ) {
			CFGenKbGenFileBuff rhs = (CFGenKbGenFileBuff)obj;
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					int cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					int cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					int cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else {
			throw new CFLibUnsupportedClassException( getClass(),
				"compareTo",
				"obj",
				obj,
				null );
		}
	}

	public String toString() {
		String ret = "<CFGenKbGenFileByXExpKeyName"
			+ " OptionalExpansionKeyNameTenantId=" + ( ( getOptionalExpansionKeyNameTenantId() == null ) ? "null" : "\"" + getOptionalExpansionKeyNameTenantId().toString() + "\"" )
			+ " OptionalExpansionKeyNameGelCacheId=" + ( ( getOptionalExpansionKeyNameGelCacheId() == null ) ? "null" : "\"" + getOptionalExpansionKeyNameGelCacheId().toString() + "\"" )
			+ " OptionalExpansionKeyNameGelId=" + ( ( getOptionalExpansionKeyNameGelId() == null ) ? "null" : "\"" + getOptionalExpansionKeyNameGelId().toString() + "\"" )
			+ "/>";
		return( ret );
	}
}fcgenkb;
