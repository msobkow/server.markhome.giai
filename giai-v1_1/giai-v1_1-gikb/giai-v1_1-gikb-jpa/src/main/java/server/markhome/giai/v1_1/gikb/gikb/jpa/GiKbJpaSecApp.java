// Description: Java 25 JPA implementation of a SecApp entity definition object.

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
	name = "SecApp", schema = "GiKb11",
	indexes = {
		@Index(name = "SecAppIdIdx", columnList = "ClusterId, SecAppId", unique = true),
		@Index(name = "SecAppClusterIdx", columnList = "ClusterId", unique = false),
		@Index(name = "SecAppUJEEMountIdx", columnList = "ClusterId, JEEMountName", unique = true),
		@Index(name = "SecAppClusterIdxCluster", columnList = "ClusterIdCluster", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaSecApp
	implements Comparable<Object>,
		IGiKbSecApp,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="ClusterId", column = @Column( name="ClusterId", nullable=false ) ),
		@AttributeOverride(name="SecAppId", column = @Column( name="SecAppId", nullable=false ) )
	})
	@EmbeddedId
	GiKbJpaSecAppPKey pkey = new GiKbJpaSecAppPKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="ClusterIdCluster", referencedColumnName="Id" )
	protected GiKbJpaCluster requiredContainerCluster;
	@OneToMany(fetch=FetchType.LAZY, mappedBy="requiredContainerApplication")
	protected Set<GiKbJpaSecForm> optionalComponentsForm;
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
	@Column( name="JEEMountName", nullable=false, length=192 )
	protected String requiredJEEMountName;

	public GiKbJpaSecApp() {
		pkey = new GiKbJpaSecAppPKey();
		requiredJEEMountName = IGiKbPubSecApp.JEEMOUNTNAME_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbSecApp.CLASS_CODE );
	}

	@Override
	public IGiKbCluster getRequiredContainerCluster() {
		return(requiredContainerCluster);
	}

	@Override
	public void setRequiredContainerCluster(IGiKbCluster argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerCluster", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaCluster) {
			requiredContainerCluster = (GiKbJpaCluster)argObj;
			if (requiredContainerCluster != null) {
				getPKey().setRequiredClusterId(requiredContainerCluster.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setContainerCluster", "argObj", argObj, "GiKbJpaCluster");
		}
	
	}

	@Override
	public void setRequiredContainerCluster(IGiKbProtCluster argObj) {
		setRequiredContainerCluster(argObj.getRequiredId());
	}

	@Override
	public void setRequiredContainerCluster(IGiKbPubCluster argObj) {
		setRequiredContainerCluster(argObj.getRequiredId());
	}

	@Override
	public void setRequiredContainerCluster(long argClusterId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerCluster", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbClusterTable targetTable = targetBackingSchema.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbCluster targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId);
		setRequiredContainerCluster(targetRec);
	}

	@Override
	public List<IGiKbSecForm> getOptionalComponentsForm() {
		List<IGiKbSecForm> retlist = (optionalComponentsForm != null) ? new ArrayList<>(optionalComponentsForm) : new ArrayList<>();
		return( retlist );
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
	public IGiKbSecAppPKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbSecAppPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaSecAppPKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaSecAppPKey");
		}
		this.pkey = (GiKbJpaSecAppPKey)pkey;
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
	public int getRequiredSecAppId() {
		return( pkey.getRequiredSecAppId() );
	}

	@Override
	public void setRequiredSecAppId( int requiredSecAppId ) {
		pkey.setRequiredSecAppId( requiredSecAppId );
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
	public String getRequiredJEEMountName() {
		return(requiredJEEMountName);
	}

	public void setRequiredJEEMountName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredJEEMountName",
				1,
				"value" );
		}
		else if( value.length() > 192 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredJEEMountName",
				1,
				"value.length()",
				value.length(),
				192 );
		}
		requiredJEEMountName = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbSecApp) {
			IGiKbSecApp rhs = (IGiKbSecApp)obj;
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
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEMountName() != null ) {
				if( rhs.getRequiredJEEMountName() != null ) {
					if( ! getRequiredJEEMountName().equals( rhs.getRequiredJEEMountName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEMountName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecAppH) {
			IGiKbSecAppH rhs = (IGiKbSecAppH)obj;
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
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEMountName() != null ) {
				if( rhs.getRequiredJEEMountName() != null ) {
					if( ! getRequiredJEEMountName().equals( rhs.getRequiredJEEMountName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEMountName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecAppHPKey) {
			IGiKbSecAppHPKey rhs = (IGiKbSecAppHPKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecAppByClusterIdxKey) {
			IGiKbSecAppByClusterIdxKey rhs = (IGiKbSecAppByClusterIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecAppByUJEEMountIdxKey) {
			IGiKbSecAppByUJEEMountIdxKey rhs = (IGiKbSecAppByUJEEMountIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredJEEMountName() != null ) {
				if( rhs.getRequiredJEEMountName() != null ) {
					if( ! getRequiredJEEMountName().equals( rhs.getRequiredJEEMountName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEMountName() != null ) {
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
		hashCode = hashCode + getRequiredSecAppId();
		if( getRequiredJEEMountName() != null ) {
			hashCode = hashCode + getRequiredJEEMountName().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbSecApp) {
			IGiKbSecApp rhs = (IGiKbSecApp)obj;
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
			if (getRequiredJEEMountName() != null) {
				if (rhs.getRequiredJEEMountName() != null) {
					cmp = getRequiredJEEMountName().compareTo( rhs.getRequiredJEEMountName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEMountName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecAppHPKey) {
			IGiKbSecAppHPKey rhs = (IGiKbSecAppHPKey)obj;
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
		else if( obj instanceof IGiKbSecAppH ) {
			IGiKbSecAppH rhs = (IGiKbSecAppH)obj;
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
			if (getRequiredJEEMountName() != null) {
				if (rhs.getRequiredJEEMountName() != null) {
					cmp = getRequiredJEEMountName().compareTo( rhs.getRequiredJEEMountName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEMountName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecAppByClusterIdxKey) {
			IGiKbSecAppByClusterIdxKey rhs = (IGiKbSecAppByClusterIdxKey)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecAppByUJEEMountIdxKey) {
			IGiKbSecAppByUJEEMountIdxKey rhs = (IGiKbSecAppByUJEEMountIdxKey)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if (getRequiredJEEMountName() != null) {
				if (rhs.getRequiredJEEMountName() != null) {
					cmp = getRequiredJEEMountName().compareTo( rhs.getRequiredJEEMountName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEMountName() != null) {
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
	public void set( IGiKbSecApp src ) {
		setSecApp( src );
	}

	@Override
	public void setSecApp( IGiKbSecApp src ) {
		setRequiredContainerCluster(src.getRequiredContainerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredJEEMountName(src.getRequiredJEEMountName());
	}

	@Override
	public void set( IGiKbSecAppH src ) {
		setSecApp( src );
	}

	@Override
	public void setSecApp( IGiKbSecAppH src ) {
		setRequiredContainerCluster(src.getRequiredClusterId());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredJEEMountName(src.getRequiredJEEMountName());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredClusterId=" + "\"" + Long.toString( getRequiredClusterId() ) + "\""
			+ " RequiredSecAppId=" + "\"" + Integer.toString( getRequiredSecAppId() ) + "\""
			+ " RequiredJEEMountName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredJEEMountName() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaSecApp" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
