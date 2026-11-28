// Description: Java 25 JPA implementation of a GelInstruction entity definition object.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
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
	name = "gelinst", schema = "GiKb11",
	indexes = {
		@Index(name = "GelInstructionIdIdx", columnList = "TenantId, GelCacheId, GelInstId", unique = true),
		@Index(name = "GelInstructionTenantIdx", columnList = "TenantId", unique = false),
		@Index(name = "GelInstructionGelCacheIdx", columnList = "TenantId, GelCacheId", unique = false),
		@Index(name = "GelInstructionChainInstIdx", columnList = "ChainInstTenantId, ChainInstGelCacheId, ChainInstGelInstId", unique = false),
		@Index(name = "GelInstructionTenantIdxTenant", columnList = "TenantIdTenant", unique = false),
		@Index(name = "GelInstructionGelCacheIdxGelCache", columnList = "TenantIdGelCache, GelCacheIdGelCache", unique = false),
		@Index(name = "GelInstructionChainInstIdxChainInst", columnList = "ChainInstTenantIdChainInst, ChainInstGelCacheIdChainInst, ChainInstGelInstIdChainInst", unique = false)
	}
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "class_code", discriminatorType = DiscriminatorType.INTEGER)
@DiscriminatorValue("43286")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGelInstruction
	implements Comparable<Object>,
		IGiKbGelInstruction,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="TenantId", column = @Column( name="TenantId", nullable=false ) ),
		@AttributeOverride(name="GelCacheId", column = @Column( name="GelCacheId", nullable=false ) ),
		@AttributeOverride(name="GelInstId", column = @Column( name="GelInstId", nullable=false ) )
	})
	@EmbeddedId
	GiKbJpaGelInstructionPKey pkey = new GiKbJpaGelInstructionPKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="TenantIdTenant", referencedColumnName="Id" )
	protected GiKbJpaTenant requiredOwnerTenant;
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="TenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="GelCacheId", referencedColumnName="GelCacheId" )
	})
	protected GiKbJpaGelCache requiredContainerGelCache;
	protected int requiredRevision;

	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumns({
		@JoinColumn( name="ChainInstTenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="ChainInstGelCacheId", referencedColumnName="GelCacheId" ),
		@JoinColumn( name="ChainInstGelInstId", referencedColumnName="GelInstId" )
	})
	protected GiKbJpaGelInstruction optionalLookupChainInst;

	@Column( name="ChainInstTenantId", nullable=true )
	protected Long optionalChainInstTenantId;
	@Column( name="ChainInstGelCacheId", nullable=true )
	protected Long optionalChainInstGelCacheId;
	@Column( name="ChainInstGelInstId", nullable=true )
	protected Long optionalChainInstGelInstId;
	@Column( name="SourceText", nullable=false, length=2000000 )
	protected String requiredSourceText;

	public GiKbJpaGelInstruction() {
		pkey = new GiKbJpaGelInstructionPKey();
		optionalChainInstTenantId = null;
		optionalChainInstGelCacheId = null;
		optionalChainInstGelInstId = null;
		requiredSourceText = IGiKbPubGelInstruction.SOURCETEXT_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelInstruction.CLASS_CODE );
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
	public IGiKbGelCache getRequiredContainerGelCache() {
		return(requiredContainerGelCache);
	}

	@Override
	public void setRequiredContainerGelCache(IGiKbGelCache argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerGelCache", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaGelCache) {
			requiredContainerGelCache = (GiKbJpaGelCache)argObj;
			if (requiredContainerGelCache != null) {
				getPKey().setRequiredTenantId(requiredContainerGelCache.getRequiredTenantId());
				getPKey().setRequiredGelCacheId(requiredContainerGelCache.getRequiredGelCacheId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setContainerGelCache", "argObj", argObj, "GiKbJpaGelCache");
		}
	
	}

	@Override
	public void setRequiredContainerGelCache(IGiKbProtGelCache argObj) {
		setRequiredContainerGelCache(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId());
	}

	@Override
	public void setRequiredContainerGelCache(IGiKbPubGelCache argObj) {
		setRequiredContainerGelCache(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId());
	}

	@Override
	public void setRequiredContainerGelCache(long argTenantId,
		long argGelCacheId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGelCache", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCacheTable targetTable = targetBackingSchema.getTableGelCache();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGelCache", 0, "IGiKbSchema.getBackingGiKb().getTableGelCache()");
		}
		IGiKbGelCache targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId, argGelCacheId);
		setRequiredContainerGelCache(targetRec);
	}

	@Override
	public IGiKbGelInstruction getOptionalLookupChainInst() {
		return(optionalLookupChainInst);
	}

	@Override
	public void setOptionalLookupChainInst(IGiKbGelInstruction argObj) {
		if(argObj == null) {
			optionalLookupChainInst = null;
		}
		else if (argObj instanceof GiKbJpaGelInstruction) {
			optionalLookupChainInst = (GiKbJpaGelInstruction)argObj;
			if (optionalLookupChainInst != null) {
				getPKey().setOptionalChainInstTenantId(optionalLookupChainInst.getRequiredTenantId());
				getPKey().setOptionalChainInstGelCacheId(optionalLookupChainInst.getRequiredGelCacheId());
				getPKey().setOptionalChainInstGelInstId(optionalLookupChainInst.getRequiredGelInstId());
			}
			else {
				getPKey().setOptionalChainInstTenantId(null);
				getPKey().setOptionalChainInstGelCacheId(null);
				getPKey().setOptionalChainInstGelInstId(null);
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupChainInst", "argObj", argObj, "GiKbJpaGelInstruction");
		}
	}

	@Override
	public void setOptionalLookupChainInst(IGiKbProtGelInstruction argObj) {
		setOptionalLookupChainInst(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupChainInst(IGiKbPubGelInstruction argObj) {
		setOptionalLookupChainInst(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupChainInst(Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupChainInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelInstructionTable targetTable = targetBackingSchema.getTableGelInstruction();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupChainInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelInstruction()");
		}
		IGiKbGelInstruction targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argChainInstTenantId, argChainInstGelCacheId, argChainInstGelInstId);
		setOptionalLookupChainInst(targetRec);
	}

	@Override
	public IGiKbGelInstructionPKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbGelInstructionPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaGelInstructionPKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaGelInstructionPKey");
		}
		this.pkey = (GiKbJpaGelInstructionPKey)pkey;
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
	public int getRequiredRevision() {
		return( requiredRevision );
	}

	@Override
	public void setRequiredRevision( int value ) {
		requiredRevision = value;
	}

	@Override
	public Long getOptionalChainInstTenantId() {
		return(optionalChainInstTenantId);
	}

	@Override
	public void setOptionalChainInstTenantId( Long value ) {
		if( value < IGiKbPubGelInstruction.CHAININSTTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalChainInstTenantId",
				1,
				"value",
				value,
				IGiKbPubGelInstruction.CHAININSTTENANTID_MIN_VALUE );
		}
		optionalChainInstTenantId = value;
	}

	@Override
	public Long getOptionalChainInstGelCacheId() {
		return(optionalChainInstGelCacheId);
	}

	@Override
	public void setOptionalChainInstGelCacheId( Long value ) {
		if( value < IGiKbPubGelInstruction.CHAININSTGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalChainInstGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelInstruction.CHAININSTGELCACHEID_MIN_VALUE );
		}
		optionalChainInstGelCacheId = value;
	}

	@Override
	public Long getOptionalChainInstGelInstId() {
		return(optionalChainInstGelInstId);
	}

	@Override
	public void setOptionalChainInstGelInstId( Long value ) {
		if( value < IGiKbPubGelInstruction.CHAININSTGELINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalChainInstGelInstId",
				1,
				"value",
				value,
				IGiKbPubGelInstruction.CHAININSTGELINSTID_MIN_VALUE );
		}
		optionalChainInstGelInstId = value;
	}

	@Override
	public String getRequiredSourceText() {
		return(requiredSourceText);
	}

	public void setRequiredSourceText( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredSourceText",
				1,
				"value" );
		}
		else if( value.length() > 2000000 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredSourceText",
				1,
				"value.length()",
				value.length(),
				2000000 );
		}
		requiredSourceText = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGelInstruction) {
			IGiKbGelInstruction rhs = (IGiKbGelInstruction)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalChainInstTenantId() != null ) {
				if( rhs.getOptionalChainInstTenantId() != null ) {
					if( ! getOptionalChainInstTenantId().equals( rhs.getOptionalChainInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalChainInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalChainInstGelCacheId() != null ) {
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					if( ! getOptionalChainInstGelCacheId().equals( rhs.getOptionalChainInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalChainInstGelInstId() != null ) {
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					if( ! getOptionalChainInstGelInstId().equals( rhs.getOptionalChainInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					return( false );
				}
			}
			if( getRequiredSourceText() != null ) {
				if( rhs.getRequiredSourceText() != null ) {
					if( ! getRequiredSourceText().equals( rhs.getRequiredSourceText() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSourceText() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelInstructionH) {
			IGiKbGelInstructionH rhs = (IGiKbGelInstructionH)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalChainInstTenantId() != null ) {
				if( rhs.getOptionalChainInstTenantId() != null ) {
					if( ! getOptionalChainInstTenantId().equals( rhs.getOptionalChainInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalChainInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalChainInstGelCacheId() != null ) {
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					if( ! getOptionalChainInstGelCacheId().equals( rhs.getOptionalChainInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalChainInstGelInstId() != null ) {
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					if( ! getOptionalChainInstGelInstId().equals( rhs.getOptionalChainInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					return( false );
				}
			}
			if( getRequiredSourceText() != null ) {
				if( rhs.getRequiredSourceText() != null ) {
					if( ! getRequiredSourceText().equals( rhs.getRequiredSourceText() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSourceText() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelInstructionHPKey) {
			IGiKbGelInstructionHPKey rhs = (IGiKbGelInstructionHPKey)obj;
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
		else if (obj instanceof IGiKbGelInstructionByTenantIdxKey) {
			IGiKbGelInstructionByTenantIdxKey rhs = (IGiKbGelInstructionByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelInstructionByGelCacheIdxKey) {
			IGiKbGelInstructionByGelCacheIdxKey rhs = (IGiKbGelInstructionByGelCacheIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelInstructionByChainIdxKey) {
			IGiKbGelInstructionByChainIdxKey rhs = (IGiKbGelInstructionByChainIdxKey)obj;
			if( getOptionalChainInstTenantId() != null ) {
				if( rhs.getOptionalChainInstTenantId() != null ) {
					if( ! getOptionalChainInstTenantId().equals( rhs.getOptionalChainInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalChainInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalChainInstGelCacheId() != null ) {
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					if( ! getOptionalChainInstGelCacheId().equals( rhs.getOptionalChainInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalChainInstGelInstId() != null ) {
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					if( ! getOptionalChainInstGelInstId().equals( rhs.getOptionalChainInstGelInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelInstId() != null ) {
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
		hashCode = hashCode + (int)( getRequiredTenantId() );
		hashCode = hashCode + (int)( getRequiredGelCacheId() );
		hashCode = hashCode + (int)( getRequiredGelInstId() );
		if( getOptionalChainInstTenantId() != null ) {
			hashCode = hashCode + getOptionalChainInstTenantId().hashCode();
		}
		if( getOptionalChainInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalChainInstGelCacheId().hashCode();
		}
		if( getOptionalChainInstGelInstId() != null ) {
			hashCode = hashCode + getOptionalChainInstGelInstId().hashCode();
		}
		if( getRequiredSourceText() != null ) {
			hashCode = hashCode + getRequiredSourceText().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGelInstruction) {
			IGiKbGelInstruction rhs = (IGiKbGelInstruction)obj;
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
			if( getOptionalChainInstTenantId() != null ) {
				Long lhsChainInstTenantId = getOptionalChainInstTenantId();
				if( rhs.getOptionalChainInstTenantId() != null ) {
					Long rhsChainInstTenantId = rhs.getOptionalChainInstTenantId();
					cmp = lhsChainInstTenantId.compareTo( rhsChainInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalChainInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalChainInstGelCacheId() != null ) {
				Long lhsChainInstGelCacheId = getOptionalChainInstGelCacheId();
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					Long rhsChainInstGelCacheId = rhs.getOptionalChainInstGelCacheId();
					cmp = lhsChainInstGelCacheId.compareTo( rhsChainInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalChainInstGelInstId() != null ) {
				Long lhsChainInstGelInstId = getOptionalChainInstGelInstId();
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					Long rhsChainInstGelInstId = rhs.getOptionalChainInstGelInstId();
					cmp = lhsChainInstGelInstId.compareTo( rhsChainInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					return( -1 );
				}
			}
			if (getRequiredSourceText() != null) {
				if (rhs.getRequiredSourceText() != null) {
					cmp = getRequiredSourceText().compareTo( rhs.getRequiredSourceText() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSourceText() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelInstructionHPKey) {
			IGiKbGelInstructionHPKey rhs = (IGiKbGelInstructionHPKey)obj;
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
		else if( obj instanceof IGiKbGelInstructionH ) {
			IGiKbGelInstructionH rhs = (IGiKbGelInstructionH)obj;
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
			if( getOptionalChainInstTenantId() != null ) {
				Long lhsChainInstTenantId = getOptionalChainInstTenantId();
				if( rhs.getOptionalChainInstTenantId() != null ) {
					Long rhsChainInstTenantId = rhs.getOptionalChainInstTenantId();
					cmp = lhsChainInstTenantId.compareTo( rhsChainInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalChainInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalChainInstGelCacheId() != null ) {
				Long lhsChainInstGelCacheId = getOptionalChainInstGelCacheId();
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					Long rhsChainInstGelCacheId = rhs.getOptionalChainInstGelCacheId();
					cmp = lhsChainInstGelCacheId.compareTo( rhsChainInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalChainInstGelInstId() != null ) {
				Long lhsChainInstGelInstId = getOptionalChainInstGelInstId();
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					Long rhsChainInstGelInstId = rhs.getOptionalChainInstGelInstId();
					cmp = lhsChainInstGelInstId.compareTo( rhsChainInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					return( -1 );
				}
			}
			if (getRequiredSourceText() != null) {
				if (rhs.getRequiredSourceText() != null) {
					cmp = getRequiredSourceText().compareTo( rhs.getRequiredSourceText() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSourceText() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelInstructionByTenantIdxKey) {
			IGiKbGelInstructionByTenantIdxKey rhs = (IGiKbGelInstructionByTenantIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelInstructionByGelCacheIdxKey) {
			IGiKbGelInstructionByGelCacheIdxKey rhs = (IGiKbGelInstructionByGelCacheIdxKey)obj;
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
			return( 0 );
		}
		else if (obj instanceof IGiKbGelInstructionByChainIdxKey) {
			IGiKbGelInstructionByChainIdxKey rhs = (IGiKbGelInstructionByChainIdxKey)obj;
			if( getOptionalChainInstTenantId() != null ) {
				Long lhsChainInstTenantId = getOptionalChainInstTenantId();
				if( rhs.getOptionalChainInstTenantId() != null ) {
					Long rhsChainInstTenantId = rhs.getOptionalChainInstTenantId();
					cmp = lhsChainInstTenantId.compareTo( rhsChainInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalChainInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalChainInstGelCacheId() != null ) {
				Long lhsChainInstGelCacheId = getOptionalChainInstGelCacheId();
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					Long rhsChainInstGelCacheId = rhs.getOptionalChainInstGelCacheId();
					cmp = lhsChainInstGelCacheId.compareTo( rhsChainInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalChainInstGelInstId() != null ) {
				Long lhsChainInstGelInstId = getOptionalChainInstGelInstId();
				if( rhs.getOptionalChainInstGelInstId() != null ) {
					Long rhsChainInstGelInstId = rhs.getOptionalChainInstGelInstId();
					cmp = lhsChainInstGelInstId.compareTo( rhsChainInstGelInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalChainInstGelInstId() != null ) {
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
	public void set( IGiKbGelInstruction src ) {
		setGelInstruction( src );
	}

	@Override
	public void setGelInstruction( IGiKbGelInstruction src ) {
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredContainerGelCache(src.getRequiredContainerGelCache());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredGelInstId(src.getRequiredGelInstId());
		setRequiredRevision( src.getRequiredRevision() );
		setOptionalLookupChainInst(src.getOptionalLookupChainInst());
		setOptionalChainInstTenantId(src.getOptionalChainInstTenantId());
		setOptionalChainInstGelCacheId(src.getOptionalChainInstGelCacheId());
		setOptionalChainInstGelInstId(src.getOptionalChainInstGelInstId());
		setRequiredSourceText(src.getRequiredSourceText());
	}

	@Override
	public void set( IGiKbGelInstructionH src ) {
		setGelInstruction( src );
	}

	@Override
	public void setGelInstruction( IGiKbGelInstructionH src ) {
		setRequiredOwnerTenant(src.getRequiredTenantId());
		setRequiredContainerGelCache(src.getRequiredTenantId(),
			src.getRequiredGelCacheId());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredGelInstId(src.getRequiredGelInstId());
		setOptionalLookupChainInst(src.getOptionalChainInstTenantId(),
			src.getOptionalChainInstGelCacheId(),
			src.getOptionalChainInstGelInstId());
		setOptionalChainInstTenantId(src.getOptionalChainInstTenantId());
		setOptionalChainInstGelCacheId(src.getOptionalChainInstGelCacheId());
		setOptionalChainInstGelInstId(src.getOptionalChainInstGelInstId());
		setRequiredSourceText(src.getRequiredSourceText());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " OptionalChainInstTenantId=" + ( ( getOptionalChainInstTenantId() == null ) ? "null" : "\"" + getOptionalChainInstTenantId().toString() + "\"" )
			+ " OptionalChainInstGelCacheId=" + ( ( getOptionalChainInstGelCacheId() == null ) ? "null" : "\"" + getOptionalChainInstGelCacheId().toString() + "\"" )
			+ " OptionalChainInstGelInstId=" + ( ( getOptionalChainInstGelInstId() == null ) ? "null" : "\"" + getOptionalChainInstGelInstId().toString() + "\"" )
			+ " RequiredSourceText=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredSourceText() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGelInstruction" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
