// Description: Java 25 implementation of a GelCounter history buffer object

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.io.*;
import java.math.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

public class GiKbBuffGelCounterH extends GiKbBuffGelInstructionH
    implements IGiKbGelCounterH
{
	protected String requiredCounterName;

    public GiKbBuffGelCounterH() {
            super();
		requiredCounterName = IGiKbPubGelCounter.COUNTERNAME_INIT_VALUE;
    }

    @Override
    public int getClassCode() {
            return( IGiKbGelCounter.CLASS_CODE );
    }

	@Override
	public String getRequiredCounterName() {
		return(requiredCounterName);
	}

	public void setRequiredCounterName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredCounterName",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredCounterName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredCounterName = value;
	}

    @Override
    public boolean equals( Object obj ) {
        if (obj == null) {
            return( false );
        }
        else if (obj instanceof IGiKbGelCounter) {
            IGiKbGelCounter rhs = (IGiKbGelCounter)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredCounterName() != null ) {
				if( rhs.getRequiredCounterName() != null ) {
					if( ! getRequiredCounterName().equals( rhs.getRequiredCounterName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCounterName() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelCounterH) {
			if (!super.equals(obj)) {
				return( false );
			}
            IGiKbGelCounterH rhs = (IGiKbGelCounterH)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredCounterName() != null ) {
				if( rhs.getRequiredCounterName() != null ) {
					if( ! getRequiredCounterName().equals( rhs.getRequiredCounterName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCounterName() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelInstructionHPKey) {
			return( super.equals(obj) );
        }
        else {
			return( super.equals(obj) );
        }
    }
    
    @Override
    public int hashCode() {
        int hashCode = super.hashCode();
		if( getRequiredCounterName() != null ) {
			hashCode = hashCode + getRequiredCounterName().hashCode();
		}
        return( hashCode & 0x7fffffff );
    }

    @Override
    public int compareTo( Object obj ) {
        int cmp;
        if (obj == null) {
            return( 1 );
        }
        else if (obj instanceof IGiKbGelCounter) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGelCounter rhs = (IGiKbGelCounter)obj;
			if (getRequiredCounterName() != null) {
				if (rhs.getRequiredCounterName() != null) {
					cmp = getRequiredCounterName().compareTo( rhs.getRequiredCounterName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCounterName() != null) {
				return( -1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGelInstructionHPKey) {
        return( super.compareTo(obj) );
        }
        else if (obj instanceof IGiKbGelCounterH) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGelCounterH rhs = (IGiKbGelCounterH)obj;
			if (getRequiredCounterName() != null) {
				if (rhs.getRequiredCounterName() != null) {
					cmp = getRequiredCounterName().compareTo( rhs.getRequiredCounterName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCounterName() != null) {
				return( -1 );
			}
            return( 0 );
        }
        else {
        return( super.compareTo(obj) );
        }
    }
	@Override
    public void set( IGiKbGelInstruction src ) {
		if( src instanceof GiKbBuffGelCounter ) {
			setGelCounter( (GiKbBuffGelCounter)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbBuffGelCounter" );
		}
    }

	@Override
    public void setGelCounter( IGiKbGelCounter src ) {
        super.setGelInstruction( src );
		setRequiredCounterName( src.getRequiredCounterName() );
    }

	@Override
    public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelCounterH ) {
			setGelCounter( (IGiKbGelCounterH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelCounterH" );
		}
    }

	@Override
    public void setGelCounter( IGiKbGelCounterH src ) {
        super.setGelInstruction( src );
		setRequiredCounterName( src.getRequiredCounterName() );
    }

    public String getXmlAttrFragment() {
        String ret = super.getXmlAttrFragment() 
			+ " RequiredCounterName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredCounterName() ) + "\"";
        return( ret );
    }

    public String toString() {
        String ret = "<GiKbBuffGelCounterH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
