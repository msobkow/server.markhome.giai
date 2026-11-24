// Description: Java 25 JPA implementation of a SecForm entity definition object.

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
	name = "SecForm", schema = "GiKb11",
	indexes = {
		@Index(name = "SecFormIdIdx", columnList = "ClusterId, SecFormId", unique = true),
		@Index(name = "SecFormClusterIdx", columnList = "ClusterId", unique = false),
		@Index(name = "SecFormSecAppIdx", columnList = "ClusterId, SecAppId", unique = false),
		@Index(name = "SecFormUJEEServletIdx", columnList = "ClusterId, SecAppId, JEEServletMapName", unique = true),
		@Index(name = "SecFormClusterIdxCluster", columnList = "ClusterIdCluster", unique = false),
		@Index(name = "SecFormSecAppIdxApplication", columnList = "ClusterIdApplication, SecAppIdApplication", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaSecForm
	implements Comparable<Object>,
		IGiKbSecForm,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="ClusterId", column = @Column( name="ClusterId", nullable=false ) ),
		@AttributeOverride(name="SecFormId", column = @Column( name="SecFormId", nullable=false ) )
	})
	@EmbeddedId
	GiKbJpaSecFormPKey pkey = new GiKbJpaSecFormPKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="ClusterIdCluster", referencedColumnName="Id" )
	protected GiKbJpaCluster requiredOwnerCluster;
	protected int requiredRevision;

	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="ClusterId", referencedColumnName="ClusterId" ),
		@JoinColumn( name="SecAppId", referencedColumnName="SecAppId" )
	})
	protected GiKbJpaSecApp requiredContainerApplication;

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column = @Column( name="CreatedByUserId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 createdByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_CREATED_BY);

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column = @Column( name="CreatedBySessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 createdBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);

	@Column(name="CreatedAt", nullable=false)
	protected LocalDateTime createdAt = LocalDateTime.now();

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column= @Column( name="UpdatedByUserId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 updatedByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_UPDATED_BY);

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column= @Column( name="UpdatedBySessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 updatedBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);

	@Column(name="UpdatedAt", nullable=false)
	protected LocalDateTime updatedAt = LocalDateTime.now();
	@Column( name="SecAppId", nullable=false )
	protected int requiredSecAppId;
	@Column( name="JEEServletMapName", nullable=false, length=192 )
	protected String requiredJEEServletMapName;

	public GiKbJpaSecForm() {
		pkey = new GiKbJpaSecFormPKey();
		requiredSecAppId = IGiKbPubSecForm.SECAPPID_INIT_VALUE;
		requiredJEEServletMapName = IGiKbPubSecForm.JEESERVLETMAPNAME_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbSecForm.CLASS_CODE );
	}

	@Override
	public IGiKbCluster getRequiredOwnerCluster() {
		return(requiredOwnerCluster);
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbCluster argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerCluster", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaCluster) {
			requiredOwnerCluster = (GiKbJpaCluster)argObj;
			if (requiredOwnerCluster != null) {
				getPKey().setRequiredClusterId(requiredOwnerCluster.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOwnerCluster", "argObj", argObj, "GiKbJpaCluster");
		}
	
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbProtCluster argObj) {
		setRequiredOwnerCluster(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbPubCluster argObj) {
		setRequiredOwnerCluster(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerCluster(long argClusterId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbClusterTable targetTable = targetBackingSchema.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbCluster targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId);
		setRequiredOwnerCluster(targetRec);
	}

	@Override
	public IGiKbSecApp getRequiredContainerApplication() {
		return(requiredContainerApplication);
	}

	@Override
	public void setRequiredContainerApplication(IGiKbSecApp argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerApplication", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaSecApp) {
			requiredContainerApplication = (GiKbJpaSecApp)argObj;
			if (requiredContainerApplication != null) {
				getPKey().setRequiredClusterId(requiredContainerApplication.getRequiredClusterId());
				getPKey().setRequiredSecAppId(requiredContainerApplication.getRequiredSecAppId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setContainerApplication", "argObj", argObj, "GiKbJpaSecApp");
		}
	}

	@Override
	public void setRequiredContainerApplication(IGiKbProtSecApp argObj) {
		setRequiredContainerApplication(argObj.getRequiredClusterId(),
			argObj.getRequiredSecAppId());
	}

	@Override
	public void setRequiredContainerApplication(IGiKbPubSecApp argObj) {
		setRequiredContainerApplication(argObj.getRequiredClusterId(),
			argObj.getRequiredSecAppId());
	}

	@Override
	public void setRequiredContainerApplication(long argClusterId,
		int argSecAppId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerApplication", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecAppTable targetTable = targetBackingSchema.getTableSecApp();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerApplication", 0, "IGiKbSchema.getBackingGiKb().getTableSecApp()");
		}
		IGiKbSecApp targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId, argSecAppId);
		setRequiredContainerApplication(targetRec);
	}

	@Override
	public CFDbKeyHash256 getCreatedByUserId() {
		return( createdByUserId );
	}

	@Override
	public void setCreatedByUserId( CFDbKeyHash256 value ) {
		if (value == null || value.isNull()) {
			throw new CFNullArgumentException(getClass(), "setCreatedByUserId", 1, "value");
		}
		createdByUserId = value;
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( createdAt );
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		if (value == null) {
			throw new CFNullArgumentException(getClass(), "setCreatedAt", 1, "value");
		}
		createdAt = value;
	}

	@Override
	public CFDbKeyHash256 getUpdatedByUserId() {
		return( updatedByUserId );
	}

	@Override
	public void setUpdatedByUserId( CFDbKeyHash256 value ) {
		if (value == null || value.isNull()) {
			throw new CFNullArgumentException(getClass(), "setUpdatedByUserId", 1, "value");
		}
		updatedByUserId = value;
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( updatedAt );
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		if (value == null) {
			throw new CFNullArgumentException(getClass(), "setUpdatedAt", 1, "value");
		}
		updatedAt = value;
	}

	@Override
	public IGiKbSecFormPKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbSecFormPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaSecFormPKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaSecFormPKey");
		}
		this.pkey = (GiKbJpaSecFormPKey)pkey;
	}

	@Override
	public long getRequiredClusterId() {
		return( pkey.getRequiredClusterId() );
	}

	@Override
	public void setRequiredClusterId( long requiredClusterId ) {
		pkey.setRequiredClusterId( requiredClusterId );
	}

	@Override
	public int getRequiredSecFormId() {
		return( pkey.getRequiredSecFormId() );
	}

	@Override
	public void setRequiredSecFormId( int requiredSecFormId ) {
		pkey.setRequiredSecFormId( requiredSecFormId );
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
	public int getRequiredSecAppId() {
		return(requiredSecAppId);
	}

	@Override
	public void setRequiredSecAppId( int value ) {
		if( value < IGiKbPubSecForm.SECAPPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredSecAppId",
				1,
				"value",
				value,
				IGiKbPubSecForm.SECAPPID_MIN_VALUE );
		}
		requiredSecAppId = value;
	}

	@Override
	public String getRequiredJEEServletMapName() {
		return(requiredJEEServletMapName);
	}

	public void setRequiredJEEServletMapName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredJEEServletMapName",
				1,
				"value" );
		}
		else if( value.length() > 192 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredJEEServletMapName",
				1,
				"value.length()",
				value.length(),
				192 );
		}
		requiredJEEServletMapName = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbSecForm) {
			IGiKbSecForm rhs = (IGiKbSecForm)obj;
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecFormH) {
			IGiKbSecFormH rhs = (IGiKbSecFormH)obj;
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecFormHPKey) {
			IGiKbSecFormHPKey rhs = (IGiKbSecFormHPKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecFormByClusterIdxKey) {
			IGiKbSecFormByClusterIdxKey rhs = (IGiKbSecFormByClusterIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecFormBySecAppIdxKey) {
			IGiKbSecFormBySecAppIdxKey rhs = (IGiKbSecFormBySecAppIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecFormByUJEEServletIdxKey) {
			IGiKbSecFormByUJEEServletIdxKey rhs = (IGiKbSecFormByUJEEServletIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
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
		hashCode = hashCode + getCreatedByUserId().hashCode();
		hashCode = hashCode + getCreatedAt().hashCode();
		hashCode = hashCode + getUpdatedByUserId().hashCode();
		hashCode = hashCode + getUpdatedAt().hashCode();
		hashCode = hashCode + (int)( getRequiredClusterId() );
		hashCode = hashCode + getRequiredSecFormId();
		hashCode = hashCode + getRequiredSecAppId();
		if( getRequiredJEEServletMapName() != null ) {
			hashCode = hashCode + getRequiredJEEServletMapName().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbSecForm) {
			IGiKbSecForm rhs = (IGiKbSecForm)obj;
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
			cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecFormHPKey) {
			IGiKbSecFormHPKey rhs = (IGiKbSecFormHPKey)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbSecFormH ) {
			IGiKbSecFormH rhs = (IGiKbSecFormH)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecFormByClusterIdxKey) {
			IGiKbSecFormByClusterIdxKey rhs = (IGiKbSecFormByClusterIdxKey)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecFormBySecAppIdxKey) {
			IGiKbSecFormBySecAppIdxKey rhs = (IGiKbSecFormBySecAppIdxKey)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecFormByUJEEServletIdxKey) {
			IGiKbSecFormByUJEEServletIdxKey rhs = (IGiKbSecFormByUJEEServletIdxKey)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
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
	public void set( IGiKbSecForm src ) {
		setSecForm( src );
	}

	@Override
	public void setSecForm( IGiKbSecForm src ) {
		setRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecFormId(src.getRequiredSecFormId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredContainerApplication(src.getRequiredContainerApplication());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredJEEServletMapName(src.getRequiredJEEServletMapName());
	}

	@Override
	public void set( IGiKbSecFormH src ) {
		setSecForm( src );
	}

	@Override
	public void setSecForm( IGiKbSecFormH src ) {
		setRequiredOwnerCluster(src.getRequiredClusterId());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecFormId(src.getRequiredSecFormId());
		setRequiredContainerApplication(src.getRequiredClusterId(),
			src.getRequiredSecAppId());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredJEEServletMapName(src.getRequiredJEEServletMapName());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredClusterId=" + "\"" + Long.toString( getRequiredClusterId() ) + "\""
			+ " RequiredSecFormId=" + "\"" + Integer.toString( getRequiredSecFormId() ) + "\""
			+ " RequiredSecAppId=" + "\"" + Integer.toString( getRequiredSecAppId() ) + "\""
			+ " RequiredJEEServletMapName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredJEEServletMapName() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaSecForm" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
