// Description: Java 25 JPA implementation of a DefClass entity definition object.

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
	name = "kbdefclass", schema = "GiKb11",
	indexes = {
		@Index(name = "DefClassIdIdx", columnList = "Id", unique = true),
		@Index(name = "DefClassName", columnList = "safe_name", unique = true),
		@Index(name = "DefClassBaseIdx", columnList = "BaseId", unique = false),
		@Index(name = "DefClassBaseIdxBaseDefClass", columnList = "BaseIdBaseDefClass", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaDefClass
	implements Comparable<Object>,
		IGiKbDefClass,
		Serializable
{
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="defclassidgen")
	@SequenceGenerator(name = "defclassidgen", allocationSize = 1, initialValue = 0, schema = "GiKb11")
	@Column( name="Id", nullable=false )
	protected short requiredId;
	protected int requiredRevision;

	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="BaseIdBaseDefClass", referencedColumnName="Id" )
	protected GiKbJpaDefClass optionalParentBaseDefClass;

	@Column( name="safe_name", nullable=false, length=32 )
	protected String requiredName;
	@Column( name="BaseId", nullable=true )
	protected Short optionalBaseId;

	public GiKbJpaDefClass() {
		requiredId = IGiKbPubDefClass.ID_INIT_VALUE;
		requiredName = IGiKbPubDefClass.NAME_INIT_VALUE;
		optionalBaseId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbDefClass.CLASS_CODE );
	}

	@Override
	public IGiKbDefClass getOptionalParentBaseDefClass() {
		return(optionalParentBaseDefClass);
	}

	@Override
	public void setOptionalParentBaseDefClass(IGiKbDefClass argObj) {
		if(argObj == null) {
			optionalParentBaseDefClass = null;
		}
		else if (argObj instanceof GiKbJpaDefClass) {
			optionalParentBaseDefClass = (GiKbJpaDefClass)argObj;
			if (optionalParentBaseDefClass != null) {
				optionalBaseId = optionalParentBaseDefClass.getRequiredId();
			}
			else {
				optionalBaseId = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setParentBaseDefClass", "argObj", argObj, "GiKbJpaDefClass");
		}
	}

	@Override
	public void setOptionalParentBaseDefClass(IGiKbProtDefClass argObj) {
		setOptionalParentBaseDefClass(argObj.getRequiredId());
	}

	@Override
	public void setOptionalParentBaseDefClass(IGiKbPubDefClass argObj) {
		setOptionalParentBaseDefClass(argObj.getRequiredId());
	}

	@Override
	public void setOptionalParentBaseDefClass(Short argBaseId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalParentBaseDefClass", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbDefClassTable targetTable = targetBackingSchema.getTableDefClass();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalParentBaseDefClass", 0, "IGiKbSchema.getBackingGiKb().getTableDefClass()");
		}
		IGiKbDefClass targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argBaseId);
		setOptionalParentBaseDefClass(targetRec);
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
		if( value < IGiKbPubDefClass.ID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredId",
				1,
				"value",
				value,
				IGiKbPubDefClass.ID_MIN_VALUE );
		}
		if( value > IGiKbPubDefClass.ID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredId",
				1,
				"value",
				value,
				IGiKbPubDefClass.ID_MAX_VALUE );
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
	public Short getOptionalBaseId() {
		return(optionalBaseId);
	}

	@Override
	public void setOptionalBaseId( Short value ) {
		if( value < IGiKbPubDefClass.BASEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBaseId",
				1,
				"value",
				value,
				IGiKbPubDefClass.BASEID_MIN_VALUE );
		}
		if( value > IGiKbPubDefClass.BASEID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalBaseId",
				1,
				"value",
				value,
				IGiKbPubDefClass.BASEID_MAX_VALUE );
		}
		optionalBaseId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbDefClass) {
			IGiKbDefClass rhs = (IGiKbDefClass)obj;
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
			if( getOptionalBaseId() != null ) {
				if( rhs.getOptionalBaseId() != null ) {
					if( ! getOptionalBaseId().equals( rhs.getOptionalBaseId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBaseId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbDefClassH) {
			IGiKbDefClassH rhs = (IGiKbDefClassH)obj;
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
			if( getOptionalBaseId() != null ) {
				if( rhs.getOptionalBaseId() != null ) {
					if( ! getOptionalBaseId().equals( rhs.getOptionalBaseId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBaseId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbDefClassHPKey) {
			IGiKbDefClassHPKey rhs = (IGiKbDefClassHPKey)obj;
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbDefClassByNameIdxKey) {
			IGiKbDefClassByNameIdxKey rhs = (IGiKbDefClassByNameIdxKey)obj;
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
		else if (obj instanceof IGiKbDefClassByBaseIdxKey) {
			IGiKbDefClassByBaseIdxKey rhs = (IGiKbDefClassByBaseIdxKey)obj;
			if( getOptionalBaseId() != null ) {
				if( rhs.getOptionalBaseId() != null ) {
					if( ! getOptionalBaseId().equals( rhs.getOptionalBaseId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBaseId() != null ) {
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
		if( getOptionalBaseId() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalBaseId();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbDefClass) {
			IGiKbDefClass rhs = (IGiKbDefClass)obj;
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
			if( getOptionalBaseId() != null ) {
				Short lhsBaseId = getOptionalBaseId();
				if( rhs.getOptionalBaseId() != null ) {
					Short rhsBaseId = rhs.getOptionalBaseId();
					cmp = lhsBaseId.compareTo( rhsBaseId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBaseId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbDefClassHPKey) {
			IGiKbDefClassHPKey rhs = (IGiKbDefClassHPKey)obj;
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbDefClassH ) {
			IGiKbDefClassH rhs = (IGiKbDefClassH)obj;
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
			if( getOptionalBaseId() != null ) {
				Short lhsBaseId = getOptionalBaseId();
				if( rhs.getOptionalBaseId() != null ) {
					Short rhsBaseId = rhs.getOptionalBaseId();
					cmp = lhsBaseId.compareTo( rhsBaseId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBaseId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbDefClassByNameIdxKey) {
			IGiKbDefClassByNameIdxKey rhs = (IGiKbDefClassByNameIdxKey)obj;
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
		else if (obj instanceof IGiKbDefClassByBaseIdxKey) {
			IGiKbDefClassByBaseIdxKey rhs = (IGiKbDefClassByBaseIdxKey)obj;
			if( getOptionalBaseId() != null ) {
				Short lhsBaseId = getOptionalBaseId();
				if( rhs.getOptionalBaseId() != null ) {
					Short rhsBaseId = rhs.getOptionalBaseId();
					cmp = lhsBaseId.compareTo( rhsBaseId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBaseId() != null ) {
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
	public void set( IGiKbDefClass src ) {
		setDefClass( src );
	}

	@Override
	public void setDefClass( IGiKbDefClass src ) {
		setRequiredId(src.getRequiredId());
		setRequiredRevision( src.getRequiredRevision() );
		setOptionalParentBaseDefClass(src.getOptionalParentBaseDefClass());
		setRequiredName(src.getRequiredName());
		setOptionalBaseId(src.getOptionalBaseId());
	}

	@Override
	public void set( IGiKbDefClassH src ) {
		setDefClass( src );
	}

	@Override
	public void setDefClass( IGiKbDefClassH src ) {
		setRequiredId(src.getRequiredId());
		setOptionalParentBaseDefClass(src.getOptionalBaseId());
		setRequiredName(src.getRequiredName());
		setOptionalBaseId(src.getOptionalBaseId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = ""
			+ " RequiredId=" + "\"" + Short.toString( getRequiredId() ) + "\""
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredId=" + "\"" + Short.toString( getRequiredId() ) + "\""
			+ " RequiredName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredName() ) + "\""
			+ " OptionalBaseId=" + ( ( getOptionalBaseId() == null ) ? "null" : "\"" + getOptionalBaseId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaDefClass" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
