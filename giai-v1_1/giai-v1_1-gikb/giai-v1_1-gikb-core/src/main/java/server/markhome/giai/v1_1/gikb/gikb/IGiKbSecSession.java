// Description: Java 25 interface for a SecSession record declementation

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
 *	IGiKbSecSession persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbSecSession
{
	public static final UUID SECSESSIONID_INIT_VALUE = UUID.fromString( "654dbba0-eda7-11e1-aff1-0800200c9a66" );
	public static final UUID SECUSERID_INIT_VALUE = UUID.fromString( "654dbba0-eda7-11e1-aff1-0800200c9a66" );
	public static final String SECDEVNAME_INIT_VALUE = new String( "" );
	public static final LocalDateTime START_INIT_VALUE = CFXmlUtil.parseTimestamp("2020-01-01T00:00:00");
	public static final UUID SECPROXYID_INIT_VALUE = UUID.fromString( "654dbba0-eda7-11e1-aff1-0800200c9a66" );
	public final static int CLASS_CODE = 0xa90d;
	public final static String S_CLASS_CODE = "a90d";

	public int getClassCode();

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredSecSessionId);
	public UUID getRequiredSecSessionId();
	public void setRequiredSecSessionId( UUID value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbSecUser getRequiredContainerSecUser();

	public void setRequiredContainerSecUser(UUID argSecUserId);

	public void setRequiredContainerSecUser(IGiKbSecUser argObj);

	public void setRequiredContainerSecUser(IGiKbProtSecUser argObj);

	public void setRequiredContainerSecUser(IGiKbPubSecUser argObj);

	public IGiKbSecUser getRequiredParentSecProxy();

	public void setRequiredParentSecProxy(UUID argSecProxyId);

	public void setRequiredParentSecProxy(IGiKbSecUser argObj);

	public void setRequiredParentSecProxy(IGiKbProtSecUser argObj);

	public void setRequiredParentSecProxy(IGiKbPubSecUser argObj);

	public UUID getRequiredSecUserId();
	public void setRequiredSecUserId( UUID value );
	public String getOptionalSecDevName();
	public void setOptionalSecDevName( String value );
	public LocalDateTime getRequiredStart();
	public void setRequiredStart( LocalDateTime value );
	public LocalDateTime getOptionalFinish();
	public void setOptionalFinish( LocalDateTime value );
	public UUID getOptionalSecProxyId();
	public void setOptionalSecProxyId( UUID value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbSecSession src );

	public void setSecSession( IGiKbSecSession src );

	public void set( IGiKbSecSessionH src );

	public void setSecSession( IGiKbSecSessionH src );

	public void set( IGiKbProtSecSession src );

	public void setSecSession( IGiKbProtSecSession src );

	public void set( IGiKbProtSecSessionH src );

	public void setSecSession( IGiKbProtSecSessionH src );

	public void set( IGiKbPubSecSession src );

	public void setSecSession( IGiKbPubSecSession src );

	public void set( IGiKbPubSecSessionH src );

	public void setSecSession( IGiKbPubSecSessionH src );

	public String getXmlAttrFragment();

	public String toString();
}
