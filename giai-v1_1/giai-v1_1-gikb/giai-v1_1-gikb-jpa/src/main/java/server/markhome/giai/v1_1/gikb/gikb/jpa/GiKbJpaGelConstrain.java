// Description: Java 25 JPA implementation of a GelConstrain entity definition object.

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
	name = "gelconstrain", schema = "GiKb11",
	indexes = {
		@Index(name = "GelConstrainIdIdx", columnList = "TenantId, GelCacheId, GelInstId", unique = true),
		@Index(name = "GelConstrainRemainderInstIdx", columnList = "RemainderTenantId, RemainderGelCacheId, RemainderInstId", unique = false),
		@Index(name = "GelConstrainRemainderInstIdxRemainder", columnList = "RemainderTenantIdRemainder, RemainderGelCacheIdRemainder, RemainderInstIdRemainder", unique = false)
	}
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorValue("43308")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGelConstrain extends GiKbJpaGelInstruction
	implements IGiKbGelConstrain
{
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumns({
		@JoinColumn( name="RemainderTenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="RemainderGelCacheId", referencedColumnName="GelCacheId" ),
		@JoinColumn( name="RemainderInstId", referencedColumnName="GelInstId" )
	})
	protected GiKbJpaGelInstruction optionalLookupRemainder;

	@Column( name="HardConstraint", nullable=true )
	protected Long optionalHardConstraint;
	@Column( name="ConstrainingName", nullable=true, length=127 )
	protected String optionalConstrainingName;
	@Column( name="RemainderTenantId", nullable=true )
	protected Long optionalRemainderTenantId;
	@Column( name="RemainderGelCacheId", nullable=false )
	protected long requiredRemainderGelCacheId;
	@Column( name="RemainderInstId", nullable=true )
	protected Long optionalRemainderInstId;

	public GiKbJpaGelConstrain() {
		super();
		optionalHardConstraint = null;
		optionalConstrainingName = null;
		optionalRemainderTenantId = null;
		requiredRemainderGelCacheId = IGiKbPubGelConstrain.REMAINDERGELCACHEID_INIT_VALUE;
		optionalRemainderInstId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelConstrain.CLASS_CODE );
	}

	@Override
	public IGiKbGelInstruction getOptionalLookupRemainder() {
		return(optionalLookupRemainder);
	}

	@Override
	public void setOptionalLookupRemainder(IGiKbGelInstruction argObj) {
		if(argObj == null) {
			optionalLookupRemainder = null;
		}
		else if (argObj instanceof GiKbJpaGelInstruction) {
			optionalLookupRemainder = (GiKbJpaGelInstruction)argObj;
			if (optionalLookupRemainder != null) {
				getPKey().setOptionalRemainderTenantId(optionalLookupRemainder.getRequiredTenantId());
				getPKey().setRequiredRemainderGelCacheId(optionalLookupRemainder.getRequiredGelCacheId());
				getPKey().setOptionalRemainderInstId(optionalLookupRemainder.getRequiredGelInstId());
			}
			else {
				getPKey().setOptionalRemainderTenantId(null);
				getPKey().setOptionalRemainderInstId(null);
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupRemainder", "argObj", argObj, "GiKbJpaGelInstruction");
		}
	}

	@Override
	public void setOptionalLookupRemainder(IGiKbProtGelInstruction argObj) {
		setOptionalLookupRemainder(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupRemainder(IGiKbPubGelInstruction argObj) {
		setOptionalLookupRemainder(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupRemainder(Long argRemainderTenantId,
		long argRemainderGelCacheId,
		Long argRemainderInstId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupRemainder", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelInstructionTable targetTable = targetBackingSchema.getTableGelInstruction();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupRemainder", 0, "IGiKbSchema.getBackingGiKb().getTableGelInstruction()");
		}
		IGiKbGelInstruction targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argRemainderTenantId, argRemainderGelCacheId, argRemainderInstId);
		setOptionalLookupRemainder(targetRec);
	}

	@Override
	public Long getOptionalHardConstraint() {
		return(optionalHardConstraint);
	}

	@Override
	public void setOptionalHardConstraint( Long value ) {
		optionalHardConstraint = value;
	}

	@Override
	public String getOptionalConstrainingName() {
		return(optionalConstrainingName);
	}

	public void setOptionalConstrainingName( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalConstrainingName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalConstrainingName = value;
	}

	@Override
	public Long getOptionalRemainderTenantId() {
		return(optionalRemainderTenantId);
	}

	@Override
	public void setOptionalRemainderTenantId( Long value ) {
		if( value < IGiKbPubGelConstrain.REMAINDERTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalRemainderTenantId",
				1,
				"value",
				value,
				IGiKbPubGelConstrain.REMAINDERTENANTID_MIN_VALUE );
		}
		optionalRemainderTenantId = value;
	}

	@Override
	public long getRequiredRemainderGelCacheId() {
		return(requiredRemainderGelCacheId);
	}

	@Override
	public void setRequiredRemainderGelCacheId( long value ) {
		if( value < IGiKbPubGelConstrain.REMAINDERGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredRemainderGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelConstrain.REMAINDERGELCACHEID_MIN_VALUE );
		}
		requiredRemainderGelCacheId = value;
	}

	@Override
	public Long getOptionalRemainderInstId() {
		return(optionalRemainderInstId);
	}

	@Override
	public void setOptionalRemainderInstId( Long value ) {
		if( value < IGiKbPubGelConstrain.REMAINDERINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalRemainderInstId",
				1,
				"value",
				value,
				IGiKbPubGelConstrain.REMAINDERINSTID_MIN_VALUE );
		}
		optionalRemainderInstId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGelConstrain) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelConstrain rhs = (IGiKbGelConstrain)obj;
			if( getOptionalHardConstraint() != null ) {
				if( rhs.getOptionalHardConstraint() != null ) {
					if( ! getOptionalHardConstraint().equals( rhs.getOptionalHardConstraint() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( false );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					if( ! getOptionalConstrainingName().equals( rhs.getOptionalConstrainingName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( false );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelConstrainH) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelConstrainH rhs = (IGiKbGelConstrainH)obj;
			if( getOptionalHardConstraint() != null ) {
				if( rhs.getOptionalHardConstraint() != null ) {
					if( ! getOptionalHardConstraint().equals( rhs.getOptionalHardConstraint() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( false );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					if( ! getOptionalConstrainingName().equals( rhs.getOptionalConstrainingName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( false );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelInstructionHPKey) {
			return( super.equals(obj) );
		}
		else if (obj instanceof IGiKbGelConstrainByRemainderIdxKey) {
			IGiKbGelConstrainByRemainderIdxKey rhs = (IGiKbGelConstrainByRemainderIdxKey)obj;
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			return( super.equals(obj) );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = super.hashCode();
		if( getOptionalHardConstraint() != null ) {
			hashCode = hashCode + getOptionalHardConstraint().hashCode();
		}
		if( getOptionalConstrainingName() != null ) {
			hashCode = hashCode + getOptionalConstrainingName().hashCode();
		}
		if( getOptionalRemainderTenantId() != null ) {
			hashCode = hashCode + getOptionalRemainderTenantId().hashCode();
		}
		hashCode = hashCode + (int)( getRequiredRemainderGelCacheId() );
		if( getOptionalRemainderInstId() != null ) {
			hashCode = hashCode + getOptionalRemainderInstId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGelConstrain) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelConstrain rhs = (IGiKbGelConstrain)obj;
			if( getOptionalHardConstraint() != null ) {
				Long lhsHardConstraint = getOptionalHardConstraint();
				if( rhs.getOptionalHardConstraint() != null ) {
					Long rhsHardConstraint = rhs.getOptionalHardConstraint();
					cmp = lhsHardConstraint.compareTo( rhsHardConstraint );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( -1 );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					cmp = getOptionalConstrainingName().compareTo( rhs.getOptionalConstrainingName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelConstrainH ) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelConstrainH rhs = (IGiKbGelConstrainH)obj;
			if( getOptionalHardConstraint() != null ) {
				Long lhsHardConstraint = getOptionalHardConstraint();
				if( rhs.getOptionalHardConstraint() != null ) {
					Long rhsHardConstraint = rhs.getOptionalHardConstraint();
					cmp = lhsHardConstraint.compareTo( rhsHardConstraint );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( -1 );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					cmp = getOptionalConstrainingName().compareTo( rhs.getOptionalConstrainingName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelConstrainByRemainderIdxKey) {
			IGiKbGelConstrainByRemainderIdxKey rhs = (IGiKbGelConstrainByRemainderIdxKey)obj;
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else {
			cmp = super.compareTo(obj);
			return( cmp );
		}
	}

	@Override
	public void set( IGiKbGelInstruction src ) {
		if( src instanceof IGiKbGelConstrain ) {
			setGelConstrain( (IGiKbGelConstrain)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbJpaGelConstrain" );
		}
	}

	@Override
	public void setGelConstrain( IGiKbGelConstrain src ) {
		super.setGelInstruction( src );
		setOptionalLookupRemainder(src.getOptionalLookupRemainder());
		setOptionalHardConstraint(src.getOptionalHardConstraint());
		setOptionalConstrainingName(src.getOptionalConstrainingName());
		setOptionalRemainderTenantId(src.getOptionalRemainderTenantId());
		setRequiredRemainderGelCacheId(src.getRequiredRemainderGelCacheId());
		setOptionalRemainderInstId(src.getOptionalRemainderInstId());
	}

	@Override
	public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelConstrainH ) {
			setGelConstrain( (IGiKbGelConstrainH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelConstrainH" );
		}
	}

	@Override
	public void setGelConstrain( IGiKbGelConstrainH src ) {
		super.setGelInstruction( src );
		setOptionalLookupRemainder(src.getOptionalRemainderTenantId(),
			src.getRequiredRemainderGelCacheId(),
			src.getOptionalRemainderInstId());
		setOptionalHardConstraint(src.getOptionalHardConstraint());
		setOptionalConstrainingName(src.getOptionalConstrainingName());
		setOptionalRemainderTenantId(src.getOptionalRemainderTenantId());
		setRequiredRemainderGelCacheId(src.getRequiredRemainderGelCacheId());
		setOptionalRemainderInstId(src.getOptionalRemainderInstId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " OptionalHardConstraint=" + ( ( getOptionalHardConstraint() == null ) ? "null" : "\"" + getOptionalHardConstraint().toString() + "\"" )
			+ " OptionalConstrainingName=" + ( ( getOptionalConstrainingName() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalConstrainingName() ) + "\"" )
			+ " OptionalRemainderTenantId=" + ( ( getOptionalRemainderTenantId() == null ) ? "null" : "\"" + getOptionalRemainderTenantId().toString() + "\"" )
			+ " RequiredRemainderGelCacheId=" + "\"" + Long.toString( getRequiredRemainderGelCacheId() ) + "\""
			+ " OptionalRemainderInstId=" + ( ( getOptionalRemainderInstId() == null ) ? "null" : "\"" + getOptionalRemainderInstId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGelConstrain" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
