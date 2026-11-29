// Description: Java 25 interface for a GelSpread record declementation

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

package server.markhome.giai.v1_1.gikb.gikb;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/**
 *	IGiKbGelSpread persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGelSpread
	extends IGiKbGelInstruction
{
	public static final String ITERATORNAME_INIT_VALUE = new String( "" );
	public static final String EXPANDBETWEEN_INIT_VALUE = new String( "" );
	public static final String EXPANDBEFORE_INIT_VALUE = new String( "" );
	public static final String EXPANDFIRST_INIT_VALUE = new String( "" );
	public static final String EXPANDEACH_INIT_VALUE = new String( "" );
	public static final String EXPANDLAST_INIT_VALUE = new String( "" );
	public static final String EXPANDLONE_INIT_VALUE = new String( "" );
	public static final String EXPANDEMPTY_INIT_VALUE = new String( "" );
	public static final String EXPANDAFTER_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa918;
	public final static String S_CLASS_CODE = "a918";

	public String getRequiredIteratorName();
	public void setRequiredIteratorName( String value );
	public String getOptionalExpandBetween();
	public void setOptionalExpandBetween( String value );
	public String getOptionalExpandBefore();
	public void setOptionalExpandBefore( String value );
	public String getOptionalExpandFirst();
	public void setOptionalExpandFirst( String value );
	public String getRequiredExpandEach();
	public void setRequiredExpandEach( String value );
	public String getOptionalExpandLast();
	public void setOptionalExpandLast( String value );
	public String getOptionalExpandLone();
	public void setOptionalExpandLone( String value );
	public String getOptionalExpandEmpty();
	public void setOptionalExpandEmpty( String value );
	public String getOptionalExpandAfter();
	public void setOptionalExpandAfter( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGelInstruction src );

	public void setGelSpread( IGiKbGelSpread src );

	public void set( IGiKbGelInstructionH src );

	public void setGelSpread( IGiKbGelSpreadH src );

	public void set( IGiKbProtGelInstruction src );

	public void setGelSpread( IGiKbProtGelSpread src );

	public void set( IGiKbProtGelInstructionH src );

	public void setGelSpread( IGiKbProtGelSpreadH src );

	public void set( IGiKbPubGelInstruction src );

	public void setGelSpread( IGiKbPubGelSpread src );

	public void set( IGiKbPubGelInstructionH src );

	public void setGelSpread( IGiKbPubGelSpreadH src );

	public String getXmlAttrFragment();

	public String toString();
}
