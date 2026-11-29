// Description: Java 25 JPA implementation of a Tool entity definition object.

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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikb.*;

@Entity
@Table(
	name = "kbtool", schema = "GiKb11",
	indexes = {
		@Index(name = "ToolIdIdx", columnList = "Id", unique = true),
		@Index(name = "ToolName", columnList = "safe_name", unique = true),
		@Index(name = "ToolReplacesIdx", columnList = "ReplacesId", unique = false),
		@Index(name = "ToolReplacesIdxReplaces", columnList = "ReplacesIdReplaces", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaTool
	implements Comparable<Object>,
		IGiKbTool,
		Serializable
{
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="toolidgen")
	@SequenceGenerator(name = "toolidgen", allocationSize = 1, initialValue = 0, schema = "GiKb11")
	@Column( name="Id", nullable=false )
	protected short requiredId;
	protected int requiredRevision;

	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="ReplacesIdReplaces", referencedColumnName="Id" )
	protected GiKbJpaTool optionalLookupReplaces;

	@Column( name="safe_name", nullable=false, length=32 )
	protected String requiredName;
	@Column( name="ReplacesId", nullable=true )
	protected Short optionalReplacesId;
	@Column( name="IsSupported", nullable=false )
	protected boolean requiredIsSupported;

	public GiKbJpaTool() {
		requiredId = IGiKbPubTool.ID_INIT_VALUE;
		requiredName = IGiKbPubTool.NAME_INIT_VALUE;
		optionalReplacesId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbTool.CLASS_CODE );
	}

	@Override
	public IGiKbTool getOptionalLookupReplaces() {
		return(optionalLookupReplaces);
	}

	@Override
	public void setOptionalLookupReplaces(IGiKbTool argObj) {
		if(argObj == null) {
			optionalLookupReplaces = null;
		}
		else if (argObj instanceof GiKbJpaTool) {
			optionalLookupReplaces = (GiKbJpaTool)argObj;
			if (optionalLookupReplaces != null) {
				optionalReplacesId = optionalLookupReplaces.getRequiredId();
			}
			else {
				optionalReplacesId = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupReplaces", "argObj", argObj, "GiKbJpaTool");
		}
	}

	@Override
	public void setOptionalLookupReplaces(IGiKbProtTool argObj) {
		setOptionalLookupReplaces(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupReplaces(IGiKbPubTool argObj) {
		setOptionalLookupReplaces(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupReplaces(Short argReplacesId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupReplaces", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingSchema.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupReplaces", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argReplacesId);
		setOptionalLookupReplaces(targetRec);
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return getRequiredId();
	}

	@Override
	public void setPKey($implCommaIJavaOptAtomType$ requiredId) {
		this.requiredId = requiredId;
	}

	@Override
	public short getRequiredId() {
		return(getPKey().getRequiredId());
	}

	@Override
	public void setRequiredId( short value ) {
		if( value < IGiKbPubTool.ID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredId",
				1,
				"value",
				value,
				IGiKbPubTool.ID_MIN_VALUE );
		}
		if( value > IGiKbPubTool.ID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredId",
				1,
				"value",
				value,
				IGiKbPubTool.ID_MAX_VALUE );
		}
		getPKey().setRequiredId(value);
	}

	@Override
	public int getRequiredRevision() {
		return( requiredRevision );
	}

	@Override
	public void setRequiredRevision( int value ) {
		requiredRevision = value;
	}

	@Override
	public String getRequiredName() {
		return(requiredName);
	}

	public void setRequiredName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredName",
				1,
				"value" );
		}
		else if( value.length() > 32 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredName",
				1,
				"value.length()",
				value.length(),
				32 );
		}
		requiredName = value;
	}

	@Override
	public Short getOptionalReplacesId() {
		return(optionalReplacesId);
	}

	@Override
	public void setOptionalReplacesId( Short value ) {
		if( value < IGiKbPubTool.REPLACESID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalReplacesId",
				1,
				"value",
				value,
				IGiKbPubTool.REPLACESID_MIN_VALUE );
		}
		if( value > IGiKbPubTool.REPLACESID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalReplacesId",
				1,
				"value",
				value,
				IGiKbPubTool.REPLACESID_MAX_VALUE );
		}
		optionalReplacesId = value;
	}

	@Override
	public boolean getRequiredIsSupported() {
		return(requiredIsSupported);
	}

	public void setRequiredIsSupported( boolean value ) {
		requiredIsSupported = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbTool) {
			IGiKbTool rhs = (IGiKbTool)obj;
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getOptionalReplacesId() != null ) {
				if( rhs.getOptionalReplacesId() != null ) {
					if( ! getOptionalReplacesId().equals( rhs.getOptionalReplacesId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalReplacesId() != null ) {
					return( false );
				}
			}
			if( getRequiredIsSupported() != rhs.getRequiredIsSupported() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolH) {
			IGiKbToolH rhs = (IGiKbToolH)obj;
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getOptionalReplacesId() != null ) {
				if( rhs.getOptionalReplacesId() != null ) {
					if( ! getOptionalReplacesId().equals( rhs.getOptionalReplacesId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalReplacesId() != null ) {
					return( false );
				}
			}
			if( getRequiredIsSupported() != rhs.getRequiredIsSupported() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolHPKey) {
			IGiKbToolHPKey rhs = (IGiKbToolHPKey)obj;
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolByNameIdxKey) {
			IGiKbToolByNameIdxKey rhs = (IGiKbToolByNameIdxKey)obj;
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolByReplacesIdxKey) {
			IGiKbToolByReplacesIdxKey rhs = (IGiKbToolByReplacesIdxKey)obj;
			if( getOptionalReplacesId() != null ) {
				if( rhs.getOptionalReplacesId() != null ) {
					if( ! getOptionalReplacesId().equals( rhs.getOptionalReplacesId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalReplacesId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			return( false );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = getPKey().hashCode();
		hashCode = ( hashCode * 0x10000 ) + getRequiredId();
		if( getRequiredName() != null ) {
			hashCode = hashCode + getRequiredName().hashCode();
		}
		if( getOptionalReplacesId() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalReplacesId();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		if( getRequiredIsSupported() ) {
			hashCode = ( hashCode * 2 ) + 1;
		}
		else {
			hashCode = hashCode * 2;
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbTool) {
			IGiKbTool rhs = (IGiKbTool)obj;
			if (getPKey() == null) {
				if (rhs.getPKey() != null) {
					return( -1 );
				}
			}
			else {
				if (rhs.getPKey() == null) {
					return( 1 );
				}
				else {
					cmp = getPKey().compareTo(rhs.getPKey());
					if (cmp != 0) {
						return( cmp );
					}
				}
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getOptionalReplacesId() != null ) {
				Short lhsReplacesId = getOptionalReplacesId();
				if( rhs.getOptionalReplacesId() != null ) {
					Short rhsReplacesId = rhs.getOptionalReplacesId();
					cmp = lhsReplacesId.compareTo( rhsReplacesId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalReplacesId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredIsSupported() ) {
				if( ! rhs.getRequiredIsSupported() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsSupported() ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolHPKey) {
			IGiKbToolHPKey rhs = (IGiKbToolHPKey)obj;
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbToolH ) {
			IGiKbToolH rhs = (IGiKbToolH)obj;
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getOptionalReplacesId() != null ) {
				Short lhsReplacesId = getOptionalReplacesId();
				if( rhs.getOptionalReplacesId() != null ) {
					Short rhsReplacesId = rhs.getOptionalReplacesId();
					cmp = lhsReplacesId.compareTo( rhsReplacesId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalReplacesId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredIsSupported() ) {
				if( ! rhs.getRequiredIsSupported() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsSupported() ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolByNameIdxKey) {
			IGiKbToolByNameIdxKey rhs = (IGiKbToolByNameIdxKey)obj;
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolByReplacesIdxKey) {
			IGiKbToolByReplacesIdxKey rhs = (IGiKbToolByReplacesIdxKey)obj;
			if( getOptionalReplacesId() != null ) {
				Short lhsReplacesId = getOptionalReplacesId();
				if( rhs.getOptionalReplacesId() != null ) {
					Short rhsReplacesId = rhs.getOptionalReplacesId();
					cmp = lhsReplacesId.compareTo( rhsReplacesId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalReplacesId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"obj",
				obj,
				null );
		}
	}

	@Override
	public void set( IGiKbTool src ) {
		setTool( src );
	}

	@Override
	public void setTool( IGiKbTool src ) {
		setRequiredId(src.getRequiredId());
		setRequiredRevision( src.getRequiredRevision() );
		setOptionalLookupReplaces(src.getOptionalLookupReplaces());
		setRequiredName(src.getRequiredName());
		setOptionalReplacesId(src.getOptionalReplacesId());
		setRequiredIsSupported(src.getRequiredIsSupported());
	}

	@Override
	public void set( IGiKbToolH src ) {
		setTool( src );
	}

	@Override
	public void setTool( IGiKbToolH src ) {
		setRequiredId(src.getRequiredId());
		setOptionalLookupReplaces(src.getOptionalReplacesId());
		setRequiredName(src.getRequiredName());
		setOptionalReplacesId(src.getOptionalReplacesId());
		setRequiredIsSupported(src.getRequiredIsSupported());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = ""
			+ " RequiredId=" + "\"" + Short.toString( getRequiredId() ) + "\""
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredId=" + "\"" + Short.toString( getRequiredId() ) + "\""
			+ " RequiredName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredName() ) + "\""
			+ " OptionalReplacesId=" + ( ( getOptionalReplacesId() == null ) ? "null" : "\"" + getOptionalReplacesId().toString() + "\"" )
			+ " RequiredIsSupported=" + (( getRequiredIsSupported() ) ? "\"true\"" : "\"false\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaTool" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
