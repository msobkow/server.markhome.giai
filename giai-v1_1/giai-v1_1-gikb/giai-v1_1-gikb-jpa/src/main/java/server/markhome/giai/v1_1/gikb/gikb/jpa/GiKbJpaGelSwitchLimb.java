// Description: Java 25 JPA implementation of a GelSwitchLimb entity definition object.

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
	name = "gellimb", schema = "GiKb11",
	indexes = {
		@Index(name = "GelSwitchLimbIdIdx", columnList = "TenantId, GelCacheId, GelInstId, LimbName", unique = true),
		@Index(name = "GelSwitchLimbTenantIdx", columnList = "TenantId", unique = false),
		@Index(name = "GelSwitchLimbSwitchIdx", columnList = "TenantId, GelCacheId, GelInstId", unique = false),
		@Index(name = "GelSwitchLimbSwitchIdxSwitch", columnList = "TenantIdSwitch, GelCacheIdSwitch, GelInstIdSwitch", unique = false),
		@Index(name = "GelSwitchLimbTenantIdxTenant", columnList = "TenantIdTenant", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGelSwitchLimb
	implements Comparable<Object>,
		IGiKbGelSwitchLimb,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="TenantId", column = @Column( name="TenantId", nullable=false ) ),
		@AttributeOverride(name="GelCacheId", column = @Column( name="GelCacheId", nullable=false ) ),
		@AttributeOverride(name="GelInstId", column = @Column( name="GelInstId", nullable=false ) ),
		@AttributeOverride(name="LimbName", column = @Column( name="LimbName", nullable=false, length=127 ) )
	})
	@EmbeddedId
	GiKbJpaGelSwitchLimbPKey pkey = new GiKbJpaGelSwitchLimbPKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="TenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="GelCacheId", referencedColumnName="GelCacheId" ),
		@JoinColumn( name="GelInstId", referencedColumnName="GelInstId" )
	})
	protected GiKbJpaGelSwitch requiredParentSwitch;
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="TenantIdTenant", referencedColumnName="Id" )
	protected GiKbJpaTenant requiredOwnerTenant;
	protected int requiredRevision;


	@Column( name="LimbExpansion", nullable=false, length=127 )
	protected String requiredLimbExpansion;

	public GiKbJpaGelSwitchLimb() {
		pkey = new GiKbJpaGelSwitchLimbPKey();
		requiredLimbExpansion = IGiKbPubGelSwitchLimb.LIMBEXPANSION_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelSwitchLimb.CLASS_CODE );
	}

	@Override
	public IGiKbGelSwitch getRequiredParentSwitch() {
		return(requiredParentSwitch);
	}

	@Override
	public void setRequiredParentSwitch(IGiKbGelSwitch argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentSwitch", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaGelSwitch) {
			requiredParentSwitch = (GiKbJpaGelSwitch)argObj;
			if (requiredParentSwitch != null) {
				getPKey().setRequiredTenantId(requiredParentSwitch.getRequiredTenantId());
				getPKey().setRequiredGelCacheId(requiredParentSwitch.getRequiredGelCacheId());
				getPKey().setRequiredGelInstId(requiredParentSwitch.getRequiredGelInstId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setParentSwitch", "argObj", argObj, "GiKbJpaGelSwitch");
		}
	
	}

	@Override
	public void setRequiredParentSwitch(IGiKbProtGelSwitch argObj) {
		setRequiredParentSwitch(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setRequiredParentSwitch(IGiKbPubGelSwitch argObj) {
		setRequiredParentSwitch(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setRequiredParentSwitch(long argTenantId,
		long argGelCacheId,
		long argGelInstId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentSwitch", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelSwitchTable targetTable = targetBackingSchema.getTableGelSwitch();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentSwitch", 0, "IGiKbSchema.getBackingGiKb().getTableGelSwitch()");
		}
		IGiKbGelSwitch targetRec = targetTable.readDerivedByPIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId, argGelCacheId, argGelInstId);
		setRequiredParentSwitch(targetRec);
	}

	@Override
	public IGiKbTenant getRequiredOwnerTenant() {
		return(requiredOwnerTenant);
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbTenant argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerTenant", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaTenant) {
			requiredOwnerTenant = (GiKbJpaTenant)argObj;
			if (requiredOwnerTenant != null) {
				getPKey().setRequiredTenantId(requiredOwnerTenant.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOwnerTenant", "argObj", argObj, "GiKbJpaTenant");
		}
	
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbProtTenant argObj) {
		setRequiredOwnerTenant(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbPubTenant argObj) {
		setRequiredOwnerTenant(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerTenant(long argTenantId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTenantTable targetTable = targetBackingSchema.getTableTenant();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb().getTableTenant()");
		}
		IGiKbTenant targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId);
		setRequiredOwnerTenant(targetRec);
	}

	@Override
	public IGiKbGelSwitchLimbPKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbGelSwitchLimbPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaGelSwitchLimbPKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaGelSwitchLimbPKey");
		}
		this.pkey = (GiKbJpaGelSwitchLimbPKey)pkey;
	}

	@Override
	public long getRequiredTenantId() {
		return( pkey.getRequiredTenantId() );
	}

	@Override
	public void setRequiredTenantId( long requiredTenantId ) {
		pkey.setRequiredTenantId( requiredTenantId );
	}

	@Override
	public long getRequiredGelCacheId() {
		return( pkey.getRequiredGelCacheId() );
	}

	@Override
	public void setRequiredGelCacheId( long requiredGelCacheId ) {
		pkey.setRequiredGelCacheId( requiredGelCacheId );
	}

	@Override
	public long getRequiredGelInstId() {
		return( pkey.getRequiredGelInstId() );
	}

	@Override
	public void setRequiredGelInstId( long requiredGelInstId ) {
		pkey.setRequiredGelInstId( requiredGelInstId );
	}

	@Override
	public String getRequiredLimbName() {
		return( pkey.getRequiredLimbName() );
	}

	@Override
	public void setRequiredLimbName( String requiredLimbName ) {
		pkey.setRequiredLimbName( requiredLimbName );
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
	public String getRequiredLimbExpansion() {
		return(requiredLimbExpansion);
	}

	public void setRequiredLimbExpansion( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredLimbExpansion",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredLimbExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredLimbExpansion = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGelSwitchLimb) {
			IGiKbGelSwitchLimb rhs = (IGiKbGelSwitchLimb)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredLimbName() != null ) {
				if( rhs.getRequiredLimbName() != null ) {
					if( ! getRequiredLimbName().equals( rhs.getRequiredLimbName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbName() != null ) {
					return( false );
				}
			}
			if( getRequiredLimbExpansion() != null ) {
				if( rhs.getRequiredLimbExpansion() != null ) {
					if( ! getRequiredLimbExpansion().equals( rhs.getRequiredLimbExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSwitchLimbH) {
			IGiKbGelSwitchLimbH rhs = (IGiKbGelSwitchLimbH)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredLimbName() != null ) {
				if( rhs.getRequiredLimbName() != null ) {
					if( ! getRequiredLimbName().equals( rhs.getRequiredLimbName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbName() != null ) {
					return( false );
				}
			}
			if( getRequiredLimbExpansion() != null ) {
				if( rhs.getRequiredLimbExpansion() != null ) {
					if( ! getRequiredLimbExpansion().equals( rhs.getRequiredLimbExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSwitchLimbHPKey) {
			IGiKbGelSwitchLimbHPKey rhs = (IGiKbGelSwitchLimbHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredLimbName() != null ) {
				if( rhs.getRequiredLimbName() != null ) {
					if( ! getRequiredLimbName().equals( rhs.getRequiredLimbName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSwitchLimbByTenantIdxKey) {
			IGiKbGelSwitchLimbByTenantIdxKey rhs = (IGiKbGelSwitchLimbByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSwitchLimbBySwitchIdxKey) {
			IGiKbGelSwitchLimbBySwitchIdxKey rhs = (IGiKbGelSwitchLimbBySwitchIdxKey)obj;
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
		else {
			return( false );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = getPKey().hashCode();
		hashCode = hashCode + (int)( getRequiredTenantId() );
		hashCode = hashCode + (int)( getRequiredGelCacheId() );
		hashCode = hashCode + (int)( getRequiredGelInstId() );
		if( getRequiredLimbName() != null ) {
			hashCode = hashCode + getRequiredLimbName().hashCode();
		}
		if( getRequiredLimbExpansion() != null ) {
			hashCode = hashCode + getRequiredLimbExpansion().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGelSwitchLimb) {
			IGiKbGelSwitchLimb rhs = (IGiKbGelSwitchLimb)obj;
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
			if (getRequiredLimbExpansion() != null) {
				if (rhs.getRequiredLimbExpansion() != null) {
					cmp = getRequiredLimbExpansion().compareTo( rhs.getRequiredLimbExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSwitchLimbHPKey) {
			IGiKbGelSwitchLimbHPKey rhs = (IGiKbGelSwitchLimbHPKey)obj;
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
			if (getRequiredLimbName() != null) {
				if (rhs.getRequiredLimbName() != null) {
					cmp = getRequiredLimbName().compareTo( rhs.getRequiredLimbName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelSwitchLimbH ) {
			IGiKbGelSwitchLimbH rhs = (IGiKbGelSwitchLimbH)obj;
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
			if (getRequiredLimbName() != null) {
				if (rhs.getRequiredLimbName() != null) {
					cmp = getRequiredLimbName().compareTo( rhs.getRequiredLimbName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbName() != null) {
				return( -1 );
			}
			if (getRequiredLimbExpansion() != null) {
				if (rhs.getRequiredLimbExpansion() != null) {
					cmp = getRequiredLimbExpansion().compareTo( rhs.getRequiredLimbExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSwitchLimbByTenantIdxKey) {
			IGiKbGelSwitchLimbByTenantIdxKey rhs = (IGiKbGelSwitchLimbByTenantIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSwitchLimbBySwitchIdxKey) {
			IGiKbGelSwitchLimbBySwitchIdxKey rhs = (IGiKbGelSwitchLimbBySwitchIdxKey)obj;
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
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"obj",
				obj,
				null );
		}
	}

	@Override
	public void set( IGiKbGelSwitchLimb src ) {
		setGelSwitchLimb( src );
	}

	@Override
	public void setGelSwitchLimb( IGiKbGelSwitchLimb src ) {
		setRequiredParentSwitch(src.getRequiredParentSwitch());
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredGelInstId(src.getRequiredGelInstId());
		setRequiredLimbName(src.getRequiredLimbName());
		setRequiredRevision( src.getRequiredRevision() );
		setRequiredLimbExpansion(src.getRequiredLimbExpansion());
	}

	@Override
	public void set( IGiKbGelSwitchLimbH src ) {
		setGelSwitchLimb( src );
	}

	@Override
	public void setGelSwitchLimb( IGiKbGelSwitchLimbH src ) {
		setRequiredParentSwitch(src.getRequiredTenantId(),
			src.getRequiredGelCacheId(),
			src.getRequiredGelInstId());
		setRequiredOwnerTenant(src.getRequiredTenantId());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredGelInstId(src.getRequiredGelInstId());
		setRequiredLimbName(src.getRequiredLimbName());
		setRequiredLimbExpansion(src.getRequiredLimbExpansion());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " RequiredLimbName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredLimbName() ) + "\""
			+ " RequiredLimbExpansion=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredLimbExpansion() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGelSwitchLimb" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
