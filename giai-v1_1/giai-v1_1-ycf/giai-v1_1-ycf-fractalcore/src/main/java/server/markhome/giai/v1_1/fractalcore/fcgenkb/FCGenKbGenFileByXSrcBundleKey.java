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

public class CFGenKbGenFileByXSrcBundleKey
	implements Comparable<Object>,
		Serializable
{
	protected Long optionalSourceBundleTenantId;
	protected Long optionalSourceBundleGelCacheId;
	protected Long optionalSourceBundleGelId;
	public CFGenKbGenFileByXSrcBundleKey() {
		optionalSourceBundleTenantId = null;
		optionalSourceBundleGelCacheId = null;
		optionalSourceBundleGelId = null;
	}

	public Long getOptionalSourceBundleTenantId() {
		return( optionalSourceBundleTenantId );
	}

	public void setOptionalSourceBundleTenantId( Long value ) {
		if( value == null ) {
			optionalSourceBundleTenantId = null;
		}
		else if( value < CFGenKbGenFileBuff.SOURCEBUNDLETENANTID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalSourceBundleTenantId",
				1,
				"value",
				value,
				CFGenKbGenFileBuff.SOURCEBUNDLETENANTID_MIN_VALUE );
		}
		else {
			optionalSourceBundleTenantId = value;
		}
	}

	public Long getOptionalSourceBundleGelCacheId() {
		return( optionalSourceBundleGelCacheId );
	}

	public void setOptionalSourceBundleGelCacheId( Long value ) {
		if( value == null ) {
			optionalSourceBundleGelCacheId = null;
		}
		else if( value < CFGenKbGenFileBuff.SOURCEBUNDLEGELCACHEID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalSourceBundleGelCacheId",
				1,
				"value",
				value,
				CFGenKbGenFileBuff.SOURCEBUNDLEGELCACHEID_MIN_VALUE );
		}
		else {
			optionalSourceBundleGelCacheId = value;
		}
	}

	public Long getOptionalSourceBundleGelId() {
		return( optionalSourceBundleGelId );
	}

	public void setOptionalSourceBundleGelId( Long value ) {
		if( value == null ) {
			optionalSourceBundleGelId = null;
		}
		else if( value < CFGenKbGenFileBuff.SOURCEBUNDLEGELID_MIN_VALUE ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				"setOptionalSourceBundleGelId",
				1,
				"value",
				value,
				CFGenKbGenFileBuff.SOURCEBUNDLEGELID_MIN_VALUE );
		}
		else {
			optionalSourceBundleGelId = value;
		}
	}

	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof CFGenKbGenFileByXSrcBundleKey ) {
			CFGenKbGenFileByXSrcBundleKey rhs = (CFGenKbGenFileByXSrcBundleKey)obj;
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof CFGenKbGenFileBuff ) {
			CFGenKbGenFileBuff rhs = (CFGenKbGenFileBuff)obj;
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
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
		if( getOptionalSourceBundleTenantId() != null ) {
			hashCode = hashCode + getOptionalSourceBundleTenantId().hashCode();
		}
		if( getOptionalSourceBundleGelCacheId() != null ) {
			hashCode = hashCode + getOptionalSourceBundleGelCacheId().hashCode();
		}
		if( getOptionalSourceBundleGelId() != null ) {
			hashCode = hashCode + getOptionalSourceBundleGelId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	public int compareTo( Object obj ) {
		if( obj == null ) {
			return( 1 );
		}
		else if( obj instanceof CFGenKbGenFileByXSrcBundleKey ) {
			CFGenKbGenFileByXSrcBundleKey rhs = (CFGenKbGenFileByXSrcBundleKey)obj;
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					int cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					int cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					int cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof CFGenKbGenFileBuff ) {
			CFGenKbGenFileBuff rhs = (CFGenKbGenFileBuff)obj;
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					int cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					int cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					int cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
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
		String ret = "<CFGenKbGenFileByXSrcBundle"
			+ " OptionalSourceBundleTenantId=" + ( ( getOptionalSourceBundleTenantId() == null ) ? "null" : "\"" + getOptionalSourceBundleTenantId().toString() + "\"" )
			+ " OptionalSourceBundleGelCacheId=" + ( ( getOptionalSourceBundleGelCacheId() == null ) ? "null" : "\"" + getOptionalSourceBundleGelCacheId().toString() + "\"" )
			+ " OptionalSourceBundleGelId=" + ( ( getOptionalSourceBundleGelId() == null ) ? "null" : "\"" + getOptionalSourceBundleGelId().toString() + "\"" )
			+ "/>";
		return( ret );
	}
}fcgenkb;
