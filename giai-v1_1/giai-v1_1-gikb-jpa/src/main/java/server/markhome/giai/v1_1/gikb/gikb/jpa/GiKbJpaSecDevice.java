// Description: Java 25 JPA implementation of a SecDevice entity definition object.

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
	name = "SecDev", schema = "GiKb11",
	indexes = {
		@Index(name = "SecDeviceIdIdx", columnList = "SecUserId, DevName", unique = true),
		@Index(name = "SecDeviceNameIdx", columnList = "SecUserId, DevName", unique = true),
		@Index(name = "SecDeviceUserIdx", columnList = "SecUserId", unique = false),
		@Index(name = "SecDeviceUserIdxSecUser", columnList = "SecUserIdSecUser", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaSecDevice
	implements Comparable<Object>,
		IGiKbSecDevice,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="SecUserId", column = @Column( name="SecUserId", nullable=false, length=16 ) ),
		@AttributeOverride(name="DevName", column = @Column( name="DevName", nullable=false, length=127 ) )
	})
	@EmbeddedId
	GiKbJpaSecDevicePKey pkey = new GiKbJpaSecDevicePKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="SecUserIdSecUser", referencedColumnName="SecUserId" )
	protected GiKbJpaSecUser requiredContainerSecUser;
	protected int requiredRevision;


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
	@Column( name="PubKey", nullable=true, length=10000 )
	protected String optionalPubKey;

	public GiKbJpaSecDevice() {
		pkey = new GiKbJpaSecDevicePKey();
		optionalPubKey = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbSecDevice.CLASS_CODE );
	}

	@Override
	public IGiKbSecUser getRequiredContainerSecUser() {
		return(requiredContainerSecUser);
	}

	@Override
	public void setRequiredContainerSecUser(IGiKbSecUser argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerSecUser", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaSecUser) {
			requiredContainerSecUser = (GiKbJpaSecUser)argObj;
			if (requiredContainerSecUser != null) {
				getPKey().setRequiredSecUserId(requiredContainerSecUser.getRequiredSecUserId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setContainerSecUser", "argObj", argObj, "GiKbJpaSecUser");
		}
	
	}

	@Override
	public void setRequiredContainerSecUser(IGiKbProtSecUser argObj) {
		setRequiredContainerSecUser(argObj.getRequiredSecUserId());
	}

	@Override
	public void setRequiredContainerSecUser(IGiKbPubSecUser argObj) {
		setRequiredContainerSecUser(argObj.getRequiredSecUserId());
	}

	@Override
	public void setRequiredContainerSecUser(UUID argSecUserId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerSecUser", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecUserTable targetTable = targetBackingSchema.getTableSecUser();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerSecUser", 0, "IGiKbSchema.getBackingGiKb().getTableSecUser()");
		}
		IGiKbSecUser targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argSecUserId);
		setRequiredContainerSecUser(targetRec);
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
	public IGiKbSecDevicePKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbSecDevicePKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaSecDevicePKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaSecDevicePKey");
		}
		this.pkey = (GiKbJpaSecDevicePKey)pkey;
	}

	@Override
	public UUID getRequiredSecUserId() {
		return( pkey.getRequiredSecUserId() );
	}

	@Override
	public void setRequiredSecUserId( UUID requiredSecUserId ) {
		pkey.setRequiredSecUserId( requiredSecUserId );
	}

	@Override
	public String getRequiredDevName() {
		return( pkey.getRequiredDevName() );
	}

	@Override
	public void setRequiredDevName( String requiredDevName ) {
		pkey.setRequiredDevName( requiredDevName );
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
	public String getOptionalPubKey() {
		return(optionalPubKey);
	}

	public void setOptionalPubKey( String value ) {
		if( value != null && value.length() > 10000 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalPubKey",
				1,
				"value.length()",
				value.length(),
				10000 );
		}
		optionalPubKey = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbSecDevice) {
			IGiKbSecDevice rhs = (IGiKbSecDevice)obj;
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
			if( getRequiredSecUserId() != null ) {
				if( rhs.getRequiredSecUserId() != null ) {
					if( ! getRequiredSecUserId().equals( rhs.getRequiredSecUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSecUserId() != null ) {
					return( false );
				}
			}
			if( getRequiredDevName() != null ) {
				if( rhs.getRequiredDevName() != null ) {
					if( ! getRequiredDevName().equals( rhs.getRequiredDevName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDevName() != null ) {
					return( false );
				}
			}
			if( getOptionalPubKey() != null ) {
				if( rhs.getOptionalPubKey() != null ) {
					if( ! getOptionalPubKey().equals( rhs.getOptionalPubKey() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPubKey() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecDeviceH) {
			IGiKbSecDeviceH rhs = (IGiKbSecDeviceH)obj;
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
			if( getRequiredSecUserId() != null ) {
				if( rhs.getRequiredSecUserId() != null ) {
					if( ! getRequiredSecUserId().equals( rhs.getRequiredSecUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSecUserId() != null ) {
					return( false );
				}
			}
			if( getRequiredDevName() != null ) {
				if( rhs.getRequiredDevName() != null ) {
					if( ! getRequiredDevName().equals( rhs.getRequiredDevName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDevName() != null ) {
					return( false );
				}
			}
			if( getOptionalPubKey() != null ) {
				if( rhs.getOptionalPubKey() != null ) {
					if( ! getOptionalPubKey().equals( rhs.getOptionalPubKey() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPubKey() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecDeviceHPKey) {
			IGiKbSecDeviceHPKey rhs = (IGiKbSecDeviceHPKey)obj;
			if( getRequiredSecUserId() != null ) {
				if( rhs.getRequiredSecUserId() != null ) {
					if( ! getRequiredSecUserId().equals( rhs.getRequiredSecUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSecUserId() != null ) {
					return( false );
				}
			}
			if( getRequiredDevName() != null ) {
				if( rhs.getRequiredDevName() != null ) {
					if( ! getRequiredDevName().equals( rhs.getRequiredDevName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDevName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecDeviceByNameIdxKey) {
			IGiKbSecDeviceByNameIdxKey rhs = (IGiKbSecDeviceByNameIdxKey)obj;
			if( getRequiredSecUserId() != null ) {
				if( rhs.getRequiredSecUserId() != null ) {
					if( ! getRequiredSecUserId().equals( rhs.getRequiredSecUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSecUserId() != null ) {
					return( false );
				}
			}
			if( getRequiredDevName() != null ) {
				if( rhs.getRequiredDevName() != null ) {
					if( ! getRequiredDevName().equals( rhs.getRequiredDevName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDevName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecDeviceByUserIdxKey) {
			IGiKbSecDeviceByUserIdxKey rhs = (IGiKbSecDeviceByUserIdxKey)obj;
			if( getRequiredSecUserId() != null ) {
				if( rhs.getRequiredSecUserId() != null ) {
					if( ! getRequiredSecUserId().equals( rhs.getRequiredSecUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSecUserId() != null ) {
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
		hashCode = hashCode + getRequiredSecUserId().hashCode();
		if( getRequiredDevName() != null ) {
			hashCode = hashCode + getRequiredDevName().hashCode();
		}
		if( getOptionalPubKey() != null ) {
			hashCode = hashCode + getOptionalPubKey().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbSecDevice) {
			IGiKbSecDevice rhs = (IGiKbSecDevice)obj;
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
			if( getOptionalPubKey() != null ) {
				if( rhs.getOptionalPubKey() != null ) {
					cmp = getOptionalPubKey().compareTo( rhs.getOptionalPubKey() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPubKey() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecDeviceHPKey) {
			IGiKbSecDeviceHPKey rhs = (IGiKbSecDeviceHPKey)obj;
			if (getRequiredSecUserId() != null) {
				if (rhs.getRequiredSecUserId() != null) {
					cmp = getRequiredSecUserId().compareTo( rhs.getRequiredSecUserId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSecUserId() != null) {
				return( -1 );
			}
			if (getRequiredDevName() != null) {
				if (rhs.getRequiredDevName() != null) {
					cmp = getRequiredDevName().compareTo( rhs.getRequiredDevName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDevName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbSecDeviceH ) {
			IGiKbSecDeviceH rhs = (IGiKbSecDeviceH)obj;
			if (getRequiredSecUserId() != null) {
				if (rhs.getRequiredSecUserId() != null) {
					cmp = getRequiredSecUserId().compareTo( rhs.getRequiredSecUserId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSecUserId() != null) {
				return( -1 );
			}
			if (getRequiredDevName() != null) {
				if (rhs.getRequiredDevName() != null) {
					cmp = getRequiredDevName().compareTo( rhs.getRequiredDevName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDevName() != null) {
				return( -1 );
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
			if( getOptionalPubKey() != null ) {
				if( rhs.getOptionalPubKey() != null ) {
					cmp = getOptionalPubKey().compareTo( rhs.getOptionalPubKey() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPubKey() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecDeviceByNameIdxKey) {
			IGiKbSecDeviceByNameIdxKey rhs = (IGiKbSecDeviceByNameIdxKey)obj;
			if (getRequiredSecUserId() != null) {
				if (rhs.getRequiredSecUserId() != null) {
					cmp = getRequiredSecUserId().compareTo( rhs.getRequiredSecUserId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSecUserId() != null) {
				return( -1 );
			}
			if (getRequiredDevName() != null) {
				if (rhs.getRequiredDevName() != null) {
					cmp = getRequiredDevName().compareTo( rhs.getRequiredDevName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDevName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecDeviceByUserIdxKey) {
			IGiKbSecDeviceByUserIdxKey rhs = (IGiKbSecDeviceByUserIdxKey)obj;
			if (getRequiredSecUserId() != null) {
				if (rhs.getRequiredSecUserId() != null) {
					cmp = getRequiredSecUserId().compareTo( rhs.getRequiredSecUserId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSecUserId() != null) {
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
	public void set( IGiKbSecDevice src ) {
		setSecDevice( src );
	}

	@Override
	public void setSecDevice( IGiKbSecDevice src ) {
		setRequiredContainerSecUser(src.getRequiredContainerSecUser());
		setRequiredSecUserId(src.getRequiredSecUserId());
		setRequiredDevName(src.getRequiredDevName());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setOptionalPubKey(src.getOptionalPubKey());
	}

	@Override
	public void set( IGiKbSecDeviceH src ) {
		setSecDevice( src );
	}

	@Override
	public void setSecDevice( IGiKbSecDeviceH src ) {
		setRequiredContainerSecUser(src.getRequiredSecUserId());
		setRequiredSecUserId(src.getRequiredSecUserId());
		setRequiredDevName(src.getRequiredDevName());
		setOptionalPubKey(src.getOptionalPubKey());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredSecUserId=" + "\"" + getRequiredSecUserId().toString() + "\""
			+ " RequiredDevName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredDevName() ) + "\""
			+ " OptionalPubKey=" + ( ( getOptionalPubKey() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalPubKey() ) + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaSecDevice" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
