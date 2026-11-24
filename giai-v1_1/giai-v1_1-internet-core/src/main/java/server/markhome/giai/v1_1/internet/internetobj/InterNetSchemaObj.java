// Description: Java 25 Schema Object implementation for InterNet.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.internet.internetobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

public class InterNetSchemaObj
	implements IInterNetSchemaObj
{
	public static final String SCHEMA_NAME = IInterNetSchema.SCHEMA_NAME;
	public static final String SCHEMA_DBNAME = IInterNetSchema.DBSCHEMA_NAME;
	protected ISecureAuthorization authorization = null;
	protected String secClusterName = "system";
	protected String secTenantName = "system";
	protected String secUserName = "system";
	protected ISecureClusterObj secCluster = null;
	protected CFDbKeyHash256 secClusterId = null;
	protected ISecureTenantObj secTenant = null;
	protected CFDbKeyHash256 secTenantId = null;
	protected ISecureSecUserObj secUser = null;
	protected CFDbKeyHash256 secSessionUserId = null;
	protected ISecureSecSessionObj secSession = null;
	protected CFDbKeyHash256 secSessionSessionId = null;
	protected String schemaDbName = SCHEMA_DBNAME;
	protected String lowerDbSchemaName = SCHEMA_DBNAME.toLowerCase();

	protected ISecureSchema secureBackingStore;
	protected IInterNetSchema internetBackingStore;
	protected IInterNetClusterTableObj clusterTableObj;
	protected IInterNetISOCcyTableObj iSOCcyTableObj;
	protected IInterNetISOCtryTableObj iSOCtryTableObj;
	protected IInterNetISOCtryCcyTableObj iSOCtryCcyTableObj;
	protected IInterNetISOCtryLangTableObj iSOCtryLangTableObj;
	protected IInterNetISOLangTableObj iSOLangTableObj;
	protected IInterNetISOTZoneTableObj iSOTZoneTableObj;
	protected IInterNetLicenseTableObj licenseTableObj;
	protected IInterNetMajorVersionTableObj majorVersionTableObj;
	protected IInterNetMimeTypeTableObj mimeTypeTableObj;
	protected IInterNetMinorVersionTableObj minorVersionTableObj;
	protected IInterNetSecClusGrpTableObj secClusGrpTableObj;
	protected IInterNetSecClusGrpMembTableObj secClusGrpMembTableObj;
	protected IInterNetSecClusRoleTableObj secClusRoleTableObj;
	protected IInterNetSecClusRoleMembTableObj secClusRoleMembTableObj;
	protected IInterNetSecSessionTableObj secSessionTableObj;
	protected IInterNetSecSysGrpTableObj secSysGrpTableObj;
	protected IInterNetSecSysGrpIncTableObj secSysGrpIncTableObj;
	protected IInterNetSecSysGrpMembTableObj secSysGrpMembTableObj;
	protected IInterNetSecSysRoleTableObj secSysRoleTableObj;
	protected IInterNetSecSysRoleEnablesTableObj secSysRoleEnablesTableObj;
	protected IInterNetSecSysRoleMembTableObj secSysRoleMembTableObj;
	protected IInterNetSecTentGrpTableObj secTentGrpTableObj;
	protected IInterNetSecTentGrpMembTableObj secTentGrpMembTableObj;
	protected IInterNetSecTentRoleTableObj secTentRoleTableObj;
	protected IInterNetSecTentRoleMembTableObj secTentRoleMembTableObj;
	protected IInterNetSecUserTableObj secUserTableObj;
	protected IInterNetSecUserEMConfTableObj secUserEMConfTableObj;
	protected IInterNetSecUserPWHistoryTableObj secUserPWHistoryTableObj;
	protected IInterNetSecUserPWResetTableObj secUserPWResetTableObj;
	protected IInterNetSecUserPasswordTableObj secUserPasswordTableObj;
	protected IInterNetSubProjectTableObj subProjectTableObj;
	protected IInterNetSysClusterTableObj sysClusterTableObj;
	protected IInterNetTableInfoTableObj tableInfoTableObj;
	protected IInterNetTenantTableObj tenantTableObj;
	protected IInterNetTldTableObj tldTableObj;
	protected IInterNetTopDomainTableObj topDomainTableObj;
	protected IInterNetTopProjectTableObj topProjectTableObj;
	protected IInterNetURLProtocolTableObj uRLProtocolTableObj;

	public InterNetSchemaObj() {

		secureBackingStore = null;
		internetBackingStore = null;
		clusterTableObj = new InterNetClusterTableObj( this );
		iSOCcyTableObj = new InterNetISOCcyTableObj( this );
		iSOCtryTableObj = new InterNetISOCtryTableObj( this );
		iSOCtryCcyTableObj = new InterNetISOCtryCcyTableObj( this );
		iSOCtryLangTableObj = new InterNetISOCtryLangTableObj( this );
		iSOLangTableObj = new InterNetISOLangTableObj( this );
		iSOTZoneTableObj = new InterNetISOTZoneTableObj( this );
		licenseTableObj = new InterNetLicenseTableObj( this );
		majorVersionTableObj = new InterNetMajorVersionTableObj( this );
		mimeTypeTableObj = new InterNetMimeTypeTableObj( this );
		minorVersionTableObj = new InterNetMinorVersionTableObj( this );
		secClusGrpTableObj = new InterNetSecClusGrpTableObj( this );
		secClusGrpMembTableObj = new InterNetSecClusGrpMembTableObj( this );
		secClusRoleTableObj = new InterNetSecClusRoleTableObj( this );
		secClusRoleMembTableObj = new InterNetSecClusRoleMembTableObj( this );
		secSessionTableObj = new InterNetSecSessionTableObj( this );
		secSysGrpTableObj = new InterNetSecSysGrpTableObj( this );
		secSysGrpIncTableObj = new InterNetSecSysGrpIncTableObj( this );
		secSysGrpMembTableObj = new InterNetSecSysGrpMembTableObj( this );
		secSysRoleTableObj = new InterNetSecSysRoleTableObj( this );
		secSysRoleEnablesTableObj = new InterNetSecSysRoleEnablesTableObj( this );
		secSysRoleMembTableObj = new InterNetSecSysRoleMembTableObj( this );
		secTentGrpTableObj = new InterNetSecTentGrpTableObj( this );
		secTentGrpMembTableObj = new InterNetSecTentGrpMembTableObj( this );
		secTentRoleTableObj = new InterNetSecTentRoleTableObj( this );
		secTentRoleMembTableObj = new InterNetSecTentRoleMembTableObj( this );
		secUserTableObj = new InterNetSecUserTableObj( this );
		secUserEMConfTableObj = new InterNetSecUserEMConfTableObj( this );
		secUserPWHistoryTableObj = new InterNetSecUserPWHistoryTableObj( this );
		secUserPWResetTableObj = new InterNetSecUserPWResetTableObj( this );
		secUserPasswordTableObj = new InterNetSecUserPasswordTableObj( this );
		subProjectTableObj = new InterNetSubProjectTableObj( this );
		sysClusterTableObj = new InterNetSysClusterTableObj( this );
		tableInfoTableObj = new InterNetTableInfoTableObj( this );
		tenantTableObj = new InterNetTenantTableObj( this );
		tldTableObj = new InterNetTldTableObj( this );
		topDomainTableObj = new InterNetTopDomainTableObj( this );
		topProjectTableObj = new InterNetTopProjectTableObj( this );
		uRLProtocolTableObj = new InterNetURLProtocolTableObj( this );
		}

	public void setSecClusterName( String value ) {
		if( ( value == null ) || ( value.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				"setClusterName",
				1,
				"value" );
		}
		secClusterName = value;
		secCluster = null;
	}

	public String getSecClusterName() {
		return( secClusterName );
	}

	public ISecureClusterObj getSecCluster() {
		if( secCluster == null ) {
			if( authorization != null ) {
				secCluster = getClusterTableObj().readClusterByIdIdx( authorization.getSecClusterId() );
			}
			else {
				secCluster = getClusterTableObj().readClusterByUDomNameIdx( secClusterName );
				if( secCluster == null && secClusterId != null && !secClusterId.isNull() ) {
					secCluster = getClusterTableObj().readClusterByIdIdx( secClusterId );
				}
			}
			if( secCluster != null ) {
				secClusterName = secCluster.getRequiredFullDomName();
				secClusterId = secCluster.getRequiredId();
				if( authorization != null ) {
					authorization.setSecCluster( secCluster );
				}
			}
		}
		return( secCluster );
	}

	public void setSecCluster( ISecureClusterObj value ) {
		secCluster = value;
		if( secCluster == null ) {
			return;
		}
		secClusterId = secCluster.getRequiredId();
		secClusterName = secCluster.getRequiredFullDomName();
		if( authorization != null ) {
			authorization.setSecCluster( secCluster );
		}
	}

	public CFDbKeyHash256 getSecClusterId() {
		return( secClusterId );
	}

	public void setSecTenantName( String value ) {
		if( ( value == null ) || ( value.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				"setTenantName",
				1,
				"value" );
		}
		secTenantName = value;
		secTenant = null;
	}

	public String getSecTenantName() {
		return( secTenantName );
	}

	public ISecureTenantObj getSecTenant() {
		if( secTenant == null ) {
			if( authorization != null ) {
				secTenant = getTenantTableObj().readTenantByIdIdx( authorization.getSecTenantId() );
			}
			else {
				secTenant = getTenantTableObj().readTenantByUNameIdx( getSecCluster().getRequiredId(), secTenantName );
				if( ( secTenant == null && secTenantId != null && !secTenantId.isNull() ) ) {
					secTenant = getTenantTableObj().readTenantByIdIdx( secTenantId );
				}
			}
			if( secTenant != null ) {
				secTenantName = secTenant.getRequiredTenantName();
				secTenantId = secTenant.getRequiredId();
				if( authorization != null ) {
					authorization.setSecTenant( secTenant );
				}
			}
		}
		return( secTenant );
	}

	public void setSecTenant( ISecureTenantObj value ) {
		secTenant = value;
		if( secTenant == null ) {
			return;
		}
		secTenantId = secTenant.getRequiredId();
		secTenantName = secTenant.getRequiredTenantName();
		if( authorization != null ) {
			authorization.setSecTenant( secTenant );
		}
	}

	public CFDbKeyHash256 getSecTenantId() {
		return( secTenantId );
	}

	public void setSecUserName( String value ) {
		if( ( value == null ) || ( value.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				"setUserName",
				1,
				"value" );
		}
		secUserName = value;
		secUser = null;
	}

	public String getSecUserName() {
		return( secUserName );
	}

	public ISecureSecUserObj getSecUser() {
		if( secUser == null ) {
			if( authorization != null ) {
				secUser = getSecUserTableObj().readSecUserByIdIdx( authorization.getSecUserId() );
			}
			else {
				secUser = getSecUserTableObj().readSecUserByULoginIdx( secUserName );
				if( ( secUser == null ) && ( secSessionUserId != null ) ) {
					secUser = getSecUserTableObj().readSecUserByIdIdx( secSessionUserId );
				}
			}
			if( secUser != null ) {
				secUserName = secUser.getRequiredLoginId();
				secSessionUserId = secUser.getRequiredSecUserId();
			}
		}
		return( secUser );
	}

	public void setSecUser( ISecureSecUserObj value ) {
		secUser = value;
		if( secUser != null ) {
			secUserName = secUser.getRequiredLoginId();
			secSessionUserId = secUser.getRequiredSecUserId();
		}
	}
	public ISecureSecSessionObj getSecSession() {
		if( secSession == null ) {
			if( authorization != null ) {
				secSession = getSecSessionTableObj().readSecSessionByIdIdx( authorization.getSecSessionId() );
			}
			else if( secSessionSessionId != null ) {
				secSession = getSecSessionTableObj().readSecSessionByIdIdx( secSessionSessionId );
			}
			if( secSession != null ) {
				secSessionSessionId = secSession.getRequiredSecSessionId();
				secSessionUserId = secSession.getRequiredSecUserId();
			}
		}
		return( secSession );
	}

	public void setSecSession( ISecureSecSessionObj value ) {
		secSession = value;
		if( secSession == null ) {
			return;
		}
		secSessionSessionId = secSession.getRequiredSecSessionId();
		secSessionUserId = secSession.getRequiredSecUserId();
		if( authorization != null ) {
			authorization.setSecSession( secSession );
		}
	}

	public void setSecSessionId( CFDbKeyHash256 value ) {
		secSessionSessionId = value;
	}

	public CFDbKeyHash256 getSecSessionSessionId() {
		return( secSessionSessionId );
	}

	public CFDbKeyHash256 getSecSessionUserId() {
		return( secSessionUserId );
	}

	public ISecureAuthorization getAuthorization() {
		return( authorization );
	}

	public void setAuthorization( ISecureAuthorization value ) {
		authorization = value;
	}

	@Override
	public ISecureSchema getSecureBackingStore() {
		return( secureBackingStore );
	}

	@Override
	public void setSecureBackingStore(ISecureSchema secureBackingStore) {
		if (secureBackingStore == null) {
			throw new CFNullArgumentException(getClass(), "setSecureBackingStore", 1, "secureBackingStore");
		}
		this.secureBackingStore = secureBackingStore;
	}

	@Override
	public IInterNetSchema getInterNetBackingStore() {
		return( internetBackingStore );
	}

	@Override
	public void setInterNetBackingStore(IInterNetSchema internetBackingStore) {
		if (internetBackingStore == null) {
			throw new CFNullArgumentException(getClass(), "setInterNetBackingStore", 1, "internetBackingStore");
		}
		this.internetBackingStore = internetBackingStore;
	}

	public String getSchemaName() {
		return( SCHEMA_NAME );
	}

	public void minimizeMemory() {
		if( clusterTableObj != null ) {
			clusterTableObj.minimizeMemory();
		}
		if( iSOCcyTableObj != null ) {
			iSOCcyTableObj.minimizeMemory();
		}
		if( iSOCtryTableObj != null ) {
			iSOCtryTableObj.minimizeMemory();
		}
		if( iSOCtryCcyTableObj != null ) {
			iSOCtryCcyTableObj.minimizeMemory();
		}
		if( iSOCtryLangTableObj != null ) {
			iSOCtryLangTableObj.minimizeMemory();
		}
		if( iSOLangTableObj != null ) {
			iSOLangTableObj.minimizeMemory();
		}
		if( iSOTZoneTableObj != null ) {
			iSOTZoneTableObj.minimizeMemory();
		}
		if( licenseTableObj != null ) {
			licenseTableObj.minimizeMemory();
		}
		if( majorVersionTableObj != null ) {
			majorVersionTableObj.minimizeMemory();
		}
		if( mimeTypeTableObj != null ) {
			mimeTypeTableObj.minimizeMemory();
		}
		if( minorVersionTableObj != null ) {
			minorVersionTableObj.minimizeMemory();
		}
		if( secClusGrpTableObj != null ) {
			secClusGrpTableObj.minimizeMemory();
		}
		if( secClusGrpMembTableObj != null ) {
			secClusGrpMembTableObj.minimizeMemory();
		}
		if( secClusRoleTableObj != null ) {
			secClusRoleTableObj.minimizeMemory();
		}
		if( secClusRoleMembTableObj != null ) {
			secClusRoleMembTableObj.minimizeMemory();
		}
		if( secSessionTableObj != null ) {
			secSessionTableObj.minimizeMemory();
		}
		if( secSysGrpTableObj != null ) {
			secSysGrpTableObj.minimizeMemory();
		}
		if( secSysGrpIncTableObj != null ) {
			secSysGrpIncTableObj.minimizeMemory();
		}
		if( secSysGrpMembTableObj != null ) {
			secSysGrpMembTableObj.minimizeMemory();
		}
		if( secSysRoleTableObj != null ) {
			secSysRoleTableObj.minimizeMemory();
		}
		if( secSysRoleEnablesTableObj != null ) {
			secSysRoleEnablesTableObj.minimizeMemory();
		}
		if( secSysRoleMembTableObj != null ) {
			secSysRoleMembTableObj.minimizeMemory();
		}
		if( secTentGrpTableObj != null ) {
			secTentGrpTableObj.minimizeMemory();
		}
		if( secTentGrpMembTableObj != null ) {
			secTentGrpMembTableObj.minimizeMemory();
		}
		if( secTentRoleTableObj != null ) {
			secTentRoleTableObj.minimizeMemory();
		}
		if( secTentRoleMembTableObj != null ) {
			secTentRoleMembTableObj.minimizeMemory();
		}
		if( secUserTableObj != null ) {
			secUserTableObj.minimizeMemory();
		}
		if( secUserEMConfTableObj != null ) {
			secUserEMConfTableObj.minimizeMemory();
		}
		if( secUserPWHistoryTableObj != null ) {
			secUserPWHistoryTableObj.minimizeMemory();
		}
		if( secUserPWResetTableObj != null ) {
			secUserPWResetTableObj.minimizeMemory();
		}
		if( secUserPasswordTableObj != null ) {
			secUserPasswordTableObj.minimizeMemory();
		}
		if( subProjectTableObj != null ) {
			subProjectTableObj.minimizeMemory();
		}
		if( sysClusterTableObj != null ) {
			sysClusterTableObj.minimizeMemory();
		}
		if( tableInfoTableObj != null ) {
			tableInfoTableObj.minimizeMemory();
		}
		if( tenantTableObj != null ) {
			tenantTableObj.minimizeMemory();
		}
		if( tldTableObj != null ) {
			tldTableObj.minimizeMemory();
		}
		if( topDomainTableObj != null ) {
			topDomainTableObj.minimizeMemory();
		}
		if( topProjectTableObj != null ) {
			topProjectTableObj.minimizeMemory();
		}
		if( uRLProtocolTableObj != null ) {
			uRLProtocolTableObj.minimizeMemory();
		}
	}

	public void logout() {
		if( authorization == null ) {
			return;
		}
		setAuthorization( null );
		CFDbKeyHash256 secSessionId = authorization.getSecSessionId();
		if( secSessionId != null ) {
			ISecureSecSessionObj secSession = getSecSessionTableObj().readSecSessionByIdIdx( secSessionId );
			if( secSession != null ) {
				if( secSession.getOptionalFinish() == null ) {
					ISecureSecSessionEditObj editSecSession = secSession.beginEdit();
					editSecSession.setOptionalFinish( LocalDateTime.now() );
					editSecSession.update();
					editSecSession = null;
				}
			}
		}
	}

	public IInterNetClusterTableObj getClusterTableObj() {
		return( clusterTableObj );
	}

	public IInterNetISOCcyTableObj getISOCcyTableObj() {
		return( iSOCcyTableObj );
	}

	public IInterNetISOCtryTableObj getISOCtryTableObj() {
		return( iSOCtryTableObj );
	}

	public IInterNetISOCtryCcyTableObj getISOCtryCcyTableObj() {
		return( iSOCtryCcyTableObj );
	}

	public IInterNetISOCtryLangTableObj getISOCtryLangTableObj() {
		return( iSOCtryLangTableObj );
	}

	public IInterNetISOLangTableObj getISOLangTableObj() {
		return( iSOLangTableObj );
	}

	public IInterNetISOTZoneTableObj getISOTZoneTableObj() {
		return( iSOTZoneTableObj );
	}

	public IInterNetLicenseTableObj getLicenseTableObj() {
		return( licenseTableObj );
	}

	public IInterNetMajorVersionTableObj getMajorVersionTableObj() {
		return( majorVersionTableObj );
	}

	public IInterNetMimeTypeTableObj getMimeTypeTableObj() {
		return( mimeTypeTableObj );
	}

	public IInterNetMinorVersionTableObj getMinorVersionTableObj() {
		return( minorVersionTableObj );
	}

	public IInterNetSecClusGrpTableObj getSecClusGrpTableObj() {
		return( secClusGrpTableObj );
	}

	public IInterNetSecClusGrpMembTableObj getSecClusGrpMembTableObj() {
		return( secClusGrpMembTableObj );
	}

	public IInterNetSecClusRoleTableObj getSecClusRoleTableObj() {
		return( secClusRoleTableObj );
	}

	public IInterNetSecClusRoleMembTableObj getSecClusRoleMembTableObj() {
		return( secClusRoleMembTableObj );
	}

	public IInterNetSecSessionTableObj getSecSessionTableObj() {
		return( secSessionTableObj );
	}

	public IInterNetSecSysGrpTableObj getSecSysGrpTableObj() {
		return( secSysGrpTableObj );
	}

	public IInterNetSecSysGrpIncTableObj getSecSysGrpIncTableObj() {
		return( secSysGrpIncTableObj );
	}

	public IInterNetSecSysGrpMembTableObj getSecSysGrpMembTableObj() {
		return( secSysGrpMembTableObj );
	}

	public IInterNetSecSysRoleTableObj getSecSysRoleTableObj() {
		return( secSysRoleTableObj );
	}

	public IInterNetSecSysRoleEnablesTableObj getSecSysRoleEnablesTableObj() {
		return( secSysRoleEnablesTableObj );
	}

	public IInterNetSecSysRoleMembTableObj getSecSysRoleMembTableObj() {
		return( secSysRoleMembTableObj );
	}

	public IInterNetSecTentGrpTableObj getSecTentGrpTableObj() {
		return( secTentGrpTableObj );
	}

	public IInterNetSecTentGrpMembTableObj getSecTentGrpMembTableObj() {
		return( secTentGrpMembTableObj );
	}

	public IInterNetSecTentRoleTableObj getSecTentRoleTableObj() {
		return( secTentRoleTableObj );
	}

	public IInterNetSecTentRoleMembTableObj getSecTentRoleMembTableObj() {
		return( secTentRoleMembTableObj );
	}

	public IInterNetSecUserTableObj getSecUserTableObj() {
		return( secUserTableObj );
	}

	public IInterNetSecUserEMConfTableObj getSecUserEMConfTableObj() {
		return( secUserEMConfTableObj );
	}

	public IInterNetSecUserPWHistoryTableObj getSecUserPWHistoryTableObj() {
		return( secUserPWHistoryTableObj );
	}

	public IInterNetSecUserPWResetTableObj getSecUserPWResetTableObj() {
		return( secUserPWResetTableObj );
	}

	public IInterNetSecUserPasswordTableObj getSecUserPasswordTableObj() {
		return( secUserPasswordTableObj );
	}

	public IInterNetSubProjectTableObj getSubProjectTableObj() {
		return( subProjectTableObj );
	}

	public IInterNetSysClusterTableObj getSysClusterTableObj() {
		return( sysClusterTableObj );
	}

	public IInterNetTableInfoTableObj getTableInfoTableObj() {
		return( tableInfoTableObj );
	}

	public IInterNetTenantTableObj getTenantTableObj() {
		return( tenantTableObj );
	}

	public IInterNetTldTableObj getTldTableObj() {
		return( tldTableObj );
	}

	public IInterNetTopDomainTableObj getTopDomainTableObj() {
		return( topDomainTableObj );
	}

	public IInterNetTopProjectTableObj getTopProjectTableObj() {
		return( topProjectTableObj );
	}

	public IInterNetURLProtocolTableObj getURLProtocolTableObj() {
		return( uRLProtocolTableObj );
	}
}
