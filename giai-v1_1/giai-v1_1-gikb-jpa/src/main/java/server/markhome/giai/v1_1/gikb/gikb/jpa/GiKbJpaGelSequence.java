// Description: Java 25 JPA implementation of a GelSequence entity definition object.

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
	name = "gelsequence", schema = "GiKb11",
	indexes = {
		@Index(name = "GelSequenceIdIdx", columnList = "TenantId, GelCacheId, GelInstId", unique = true),
		@Index(name = "GelSequenceFirstInstIdx", columnList = "FirstInstTenantId, FirstInstGelCacheId, FirstInstId", unique = false),
		@Index(name = "GelSequenceLastInstIdx", columnList = "LastInstTenantId, LastInstGelCacheId, LastInstId", unique = false),
		@Index(name = "GelSequenceFirstInstIdxFirstInst", columnList = "FirstInstTenantIdFirstInst, FirstInstGelCacheIdFirstInst, FirstInstIdFirstInst", unique = false),
		@Index(name = "GelSequenceLastInstIdxLastInst", columnList = "LastInstTenantIdLastInst, LastInstGelCacheIdLastInst, LastInstIdLastInst", unique = false)
	}
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorValue("43293")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGelSequence extends GiKbJpaGelInstruction
	implements IGiKbGelSequence
{
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumns({
		@JoinColumn( name="FirstInstTenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="FirstInstGelCacheId", referencedColumnName="GelCacheId" ),
		@JoinColumn( name="FirstInstId", referencedColumnName="GelInstId" )
	})
	protected GiKbJpaGelCall optionalLookupFirstInst;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumns({
		@JoinColumn( name="LastInstTenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="LastInstGelCacheId", referencedColumnName="GelCacheId" ),
		@JoinColumn( name="LastInstId", referencedColumnName="GelInstId" )
	})
	protected GiKbJpaGelCall optionalLookupLastInst;
	@OneToMany(fetch=FetchType.LAZY, mappedBy="optionalParentSeqInst")
	protected Set<GiKbJpaGelCall> optionalChildrenCalls;

	@Column( name="FirstInstTenantId", nullable=true )
	protected Long optionalFirstInstTenantId;
	@Column( name="FirstInstGelCacheId", nullable=true )
	protected Long optionalFirstInstGelCacheId;
	@Column( name="FirstInstId", nullable=true )
	protected Long optionalFirstInstId;
	@Column( name="LastInstTenantId", nullable=true )
	protected Long optionalLastInstTenantId;
	@Column( name="LastInstGelCacheId", nullable=true )
	protected Long optionalLastInstGelCacheId;
	@Column( name="LastInstId", nullable=true )
	protected Long optionalLastInstId;

	public GiKbJpaGelSequence() {
		super();
		optionalFirstInstTenantId = null;
		optionalFirstInstGelCacheId = null;
		optionalFirstInstId = null;
		optionalLastInstTenantId = null;
		optionalLastInstGelCacheId = null;
		optionalLastInstId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelSequence.CLASS_CODE );
	}

	@Override
	public IGiKbGelCall getOptionalLookupFirstInst() {
		return(optionalLookupFirstInst);
	}

	@Override
	public void setOptionalLookupFirstInst(IGiKbGelCall argObj) {
		if(argObj == null) {
			optionalLookupFirstInst = null;
		}
		else if (argObj instanceof GiKbJpaGelCall) {
			optionalLookupFirstInst = (GiKbJpaGelCall)argObj;
			if (optionalLookupFirstInst != null) {
				getPKey().setOptionalFirstInstTenantId(optionalLookupFirstInst.getRequiredTenantId());
				getPKey().setOptionalFirstInstGelCacheId(optionalLookupFirstInst.getRequiredGelCacheId());
				getPKey().setOptionalFirstInstId(optionalLookupFirstInst.getRequiredGelInstId());
			}
			else {
				getPKey().setOptionalFirstInstTenantId(null);
				getPKey().setOptionalFirstInstGelCacheId(null);
				getPKey().setOptionalFirstInstId(null);
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupFirstInst", "argObj", argObj, "GiKbJpaGelCall");
		}
	}

	@Override
	public void setOptionalLookupFirstInst(IGiKbProtGelCall argObj) {
		setOptionalLookupFirstInst(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupFirstInst(IGiKbPubGelCall argObj) {
		setOptionalLookupFirstInst(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupFirstInst(Long argFirstInstTenantId,
		Long argFirstInstGelCacheId,
		Long argFirstInstId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupFirstInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingSchema.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupFirstInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbGelCall targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argFirstInstTenantId, argFirstInstGelCacheId, argFirstInstId);
		setOptionalLookupFirstInst(targetRec);
	}

	@Override
	public IGiKbGelCall getOptionalLookupLastInst() {
		return(optionalLookupLastInst);
	}

	@Override
	public void setOptionalLookupLastInst(IGiKbGelCall argObj) {
		if(argObj == null) {
			optionalLookupLastInst = null;
		}
		else if (argObj instanceof GiKbJpaGelCall) {
			optionalLookupLastInst = (GiKbJpaGelCall)argObj;
			if (optionalLookupLastInst != null) {
				getPKey().setOptionalLastInstTenantId(optionalLookupLastInst.getRequiredTenantId());
				getPKey().setOptionalLastInstGelCacheId(optionalLookupLastInst.getRequiredGelCacheId());
				getPKey().setOptionalLastInstId(optionalLookupLastInst.getRequiredGelInstId());
			}
			else {
				getPKey().setOptionalLastInstTenantId(null);
				getPKey().setOptionalLastInstGelCacheId(null);
				getPKey().setOptionalLastInstId(null);
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupLastInst", "argObj", argObj, "GiKbJpaGelCall");
		}
	}

	@Override
	public void setOptionalLookupLastInst(IGiKbProtGelCall argObj) {
		setOptionalLookupLastInst(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupLastInst(IGiKbPubGelCall argObj) {
		setOptionalLookupLastInst(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupLastInst(Long argLastInstTenantId,
		Long argLastInstGelCacheId,
		Long argLastInstId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupLastInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingSchema.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupLastInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbGelCall targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argLastInstTenantId, argLastInstGelCacheId, argLastInstId);
		setOptionalLookupLastInst(targetRec);
	}

	@Override
	public List<IGiKbGelCall> getOptionalChildrenCalls() {
		List<IGiKbGelCall> retlist = (optionalChildrenCalls != null) ? new ArrayList<>(optionalChildrenCalls) : new ArrayList<>();
		return( retlist );
	}

	@Override
	public Long getOptionalFirstInstTenantId() {
		return(optionalFirstInstTenantId);
	}

	@Override
	public void setOptionalFirstInstTenantId( Long value ) {
		if( value < IGiKbPubGelSequence.FIRSTINSTTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalFirstInstTenantId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.FIRSTINSTTENANTID_MIN_VALUE );
		}
		optionalFirstInstTenantId = value;
	}

	@Override
	public Long getOptionalFirstInstGelCacheId() {
		return(optionalFirstInstGelCacheId);
	}

	@Override
	public void setOptionalFirstInstGelCacheId( Long value ) {
		if( value < IGiKbPubGelSequence.FIRSTINSTGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalFirstInstGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.FIRSTINSTGELCACHEID_MIN_VALUE );
		}
		optionalFirstInstGelCacheId = value;
	}

	@Override
	public Long getOptionalFirstInstId() {
		return(optionalFirstInstId);
	}

	@Override
	public void setOptionalFirstInstId( Long value ) {
		if( value < IGiKbPubGelSequence.FIRSTINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalFirstInstId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.FIRSTINSTID_MIN_VALUE );
		}
		optionalFirstInstId = value;
	}

	@Override
	public Long getOptionalLastInstTenantId() {
		return(optionalLastInstTenantId);
	}

	@Override
	public void setOptionalLastInstTenantId( Long value ) {
		if( value < IGiKbPubGelSequence.LASTINSTTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalLastInstTenantId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.LASTINSTTENANTID_MIN_VALUE );
		}
		optionalLastInstTenantId = value;
	}

	@Override
	public Long getOptionalLastInstGelCacheId() {
		return(optionalLastInstGelCacheId);
	}

	@Override
	public void setOptionalLastInstGelCacheId( Long value ) {
		if( value < IGiKbPubGelSequence.LASTINSTGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalLastInstGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.LASTINSTGELCACHEID_MIN_VALUE );
		}
		optionalLastInstGelCacheId = value;
	}

	@Override
	public Long getOptionalLastInstId() {
		return(optionalLastInstId);
	}

	@Override
	public void setOptionalLastInstId( Long value ) {
		if( value < IGiKbPubGelSequence.LASTINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalLastInstId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.LASTINSTID_MIN_VALUE );
		}
		optionalLastInstId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGelSequence) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelSequence rhs = (IGiKbGelSequence)obj;
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSequenceH) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelSequenceH rhs = (IGiKbGelSequenceH)obj;
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelInstructionHPKey) {
			return( super.equals(obj) );
		}
		else if (obj instanceof IGiKbGelSequenceByFirstInstIdxKey) {
			IGiKbGelSequenceByFirstInstIdxKey rhs = (IGiKbGelSequenceByFirstInstIdxKey)obj;
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSequenceByLastInstIdxKey) {
			IGiKbGelSequenceByLastInstIdxKey rhs = (IGiKbGelSequenceByLastInstIdxKey)obj;
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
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
		if( getOptionalFirstInstTenantId() != null ) {
			hashCode = hashCode + getOptionalFirstInstTenantId().hashCode();
		}
		if( getOptionalFirstInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalFirstInstGelCacheId().hashCode();
		}
		if( getOptionalFirstInstId() != null ) {
			hashCode = hashCode + getOptionalFirstInstId().hashCode();
		}
		if( getOptionalLastInstTenantId() != null ) {
			hashCode = hashCode + getOptionalLastInstTenantId().hashCode();
		}
		if( getOptionalLastInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalLastInstGelCacheId().hashCode();
		}
		if( getOptionalLastInstId() != null ) {
			hashCode = hashCode + getOptionalLastInstId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGelSequence) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelSequence rhs = (IGiKbGelSequence)obj;
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelSequenceH ) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelSequenceH rhs = (IGiKbGelSequenceH)obj;
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSequenceByFirstInstIdxKey) {
			IGiKbGelSequenceByFirstInstIdxKey rhs = (IGiKbGelSequenceByFirstInstIdxKey)obj;
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSequenceByLastInstIdxKey) {
			IGiKbGelSequenceByLastInstIdxKey rhs = (IGiKbGelSequenceByLastInstIdxKey)obj;
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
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
		if( src instanceof IGiKbGelSequence ) {
			setGelSequence( (IGiKbGelSequence)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbJpaGelSequence" );
		}
	}

	@Override
	public void setGelSequence( IGiKbGelSequence src ) {
		super.setGelInstruction( src );
		setOptionalLookupFirstInst(src.getOptionalLookupFirstInst());
		setOptionalLookupLastInst(src.getOptionalLookupLastInst());
		setOptionalFirstInstTenantId(src.getOptionalFirstInstTenantId());
		setOptionalFirstInstGelCacheId(src.getOptionalFirstInstGelCacheId());
		setOptionalFirstInstId(src.getOptionalFirstInstId());
		setOptionalLastInstTenantId(src.getOptionalLastInstTenantId());
		setOptionalLastInstGelCacheId(src.getOptionalLastInstGelCacheId());
		setOptionalLastInstId(src.getOptionalLastInstId());
	}

	@Override
	public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelSequenceH ) {
			setGelSequence( (IGiKbGelSequenceH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelSequenceH" );
		}
	}

	@Override
	public void setGelSequence( IGiKbGelSequenceH src ) {
		super.setGelInstruction( src );
		setOptionalLookupFirstInst(src.getOptionalFirstInstTenantId(),
			src.getOptionalFirstInstGelCacheId(),
			src.getOptionalFirstInstId());
		setOptionalLookupLastInst(src.getOptionalLastInstTenantId(),
			src.getOptionalLastInstGelCacheId(),
			src.getOptionalLastInstId());
		setOptionalFirstInstTenantId(src.getOptionalFirstInstTenantId());
		setOptionalFirstInstGelCacheId(src.getOptionalFirstInstGelCacheId());
		setOptionalFirstInstId(src.getOptionalFirstInstId());
		setOptionalLastInstTenantId(src.getOptionalLastInstTenantId());
		setOptionalLastInstGelCacheId(src.getOptionalLastInstGelCacheId());
		setOptionalLastInstId(src.getOptionalLastInstId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " OptionalFirstInstTenantId=" + ( ( getOptionalFirstInstTenantId() == null ) ? "null" : "\"" + getOptionalFirstInstTenantId().toString() + "\"" )
			+ " OptionalFirstInstGelCacheId=" + ( ( getOptionalFirstInstGelCacheId() == null ) ? "null" : "\"" + getOptionalFirstInstGelCacheId().toString() + "\"" )
			+ " OptionalFirstInstId=" + ( ( getOptionalFirstInstId() == null ) ? "null" : "\"" + getOptionalFirstInstId().toString() + "\"" )
			+ " OptionalLastInstTenantId=" + ( ( getOptionalLastInstTenantId() == null ) ? "null" : "\"" + getOptionalLastInstTenantId().toString() + "\"" )
			+ " OptionalLastInstGelCacheId=" + ( ( getOptionalLastInstGelCacheId() == null ) ? "null" : "\"" + getOptionalLastInstGelCacheId().toString() + "\"" )
			+ " OptionalLastInstId=" + ( ( getOptionalLastInstId() == null ) ? "null" : "\"" + getOptionalLastInstId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGelSequence" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
