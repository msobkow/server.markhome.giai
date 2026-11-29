// Description: Java 25 edit object instance implementation for GiKb SecUser.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbSecUserEditObj
	implements IGiKbSecUserEditObj
{
	protected IGiKbSecUserObj orig;
	protected IGiKbSecUser rec;
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected List<IGiKbSecDeviceObj> optionalComponentsSecDev;
	protected IGiKbSecDeviceObj optionalLookupDefDev;
	protected List<IGiKbSecSessionObj> optionalComponentsSecSess;
	protected List<IGiKbSecSessionObj> optionalChildrenSecProxy;
	protected List<IGiKbSecGrpMembObj> optionalChildrenSecGrpMemb;
	protected List<IGiKbTSecGrpMembObj> optionalChildrenTSecGrpMemb;

	public GiKbSecUserEditObj( IGiKbSecUserObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbSecUser origRec = orig.getRec();
		rec.set( origRec );
		optionalLookupDefDev = null;
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbSecUser rec = getRec();
			createdBy = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getCreatedByUserId() );
		}
		return( createdBy );
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( getRec().getCreatedAt() );
	}

	@Override
	public IGiKbSecUserObj getUpdatedBy() {
		if( updatedBy == null ) {
			IGiKbSecUser rec = getRec();
			updatedBy = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getUpdatedByUserId() );
		}
		return( updatedBy );
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( getRec().getUpdatedAt() );
	}

	@Override
	public void setCreatedBy( IGiKbSecUserObj value ) {
		createdBy = value;
		if( value != null ) {
			getRec().setCreatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		getRec().setCreatedAt( value );
	}

	@Override
	public void setUpdatedBy( IGiKbSecUserObj value ) {
		updatedBy = value;
		if( value != null ) {
			getRec().setUpdatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		getRec().setUpdatedAt( value );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getSecUserTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "SecUser" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredLoginId();
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( Class qualifyingClass, String objName ) {
		ICFAnyObj topContainer = getObjQualifier( qualifyingClass );
		if( topContainer == null ) {
			return( null );
		}
		ICFAnyObj namedObject = topContainer.getNamedObject( objName );
		return( namedObject );
	}

	@Override
	public ICFAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFAnyObj subObj = null;
		ICFAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( subObj == null ) {
			try {
				if (nextName == null) {
					throw new CFNullArgumentException(getClass(), "getNamedObject", 0, "RequiredDevName");
				}
				String natNextName = nextName;
				subObj = ((IGiKbSchemaObj)getSchema()).getSecDeviceTableObj().readSecDeviceByNameIdx( getRequiredSecUserId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	@Override
	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	@Override
	public String getObjFullName() {
		String fullName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				fullName = containerName + "." + fullName;
				container = container.getObjScope();
			}
		}
		return( fullName );
	}

	@Override
	public IGiKbSecUserObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbSecUserObj retobj = getSchema().getSecUserTableObj().realiseSecUser( (IGiKbSecUserObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsSecUser().forget();
	}

	@Override
	public IGiKbSecUserObj read() {
		IGiKbSecUserObj retval = getOrigAsSecUser().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecUserObj read( boolean forceRead ) {
		IGiKbSecUserObj retval = getOrigAsSecUser().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecUserObj create() {
		copyRecToOrig();
		IGiKbSecUserObj retobj = ((IGiKbSchemaObj)getOrigAsSecUser().getSchema()).getSecUserTableObj().createSecUser( getOrigAsSecUser() );
		if( retobj == getOrigAsSecUser() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbSecUserEditObj update() {
		getSchema().getSecUserTableObj().updateSecUser( (IGiKbSecUserObj)this );
		return( null );
	}

	@Override
	public GiKbSecUserEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getSecUserTableObj().deleteSecUser( getOrigAsSecUser() );
		return( null );
	}

	@Override
	public IGiKbSecUserTableObj getSecUserTable() {
		return( orig.getSchema().getSecUserTableObj() );
	}

	@Override
	public IGiKbSecUserEditObj getEdit() {
		return( (IGiKbSecUserEditObj)this );
	}

	@Override
	public IGiKbSecUserEditObj getEditAsSecUser() {
		return( (IGiKbSecUserEditObj)this );
	}

	@Override
	public IGiKbSecUserEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbSecUserObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbSecUserObj getOrigAsSecUser() {
		return( (IGiKbSecUserObj)orig );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public IGiKbSecUser getRec() {
		if( rec == null ) {
			rec = getOrigAsSecUser().getSchema().getGiKbBackingStore().getGiKbFactory().getFactorySecUser().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbSecUser value ) {
		if( rec != value ) {
			rec = value;
			optionalLookupDefDev = null;
		}
	}

	@Override
	public IGiKbSecUser getSecUserRec() {
		return( (IGiKbSecUser)getRec() );
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( $implCommaIJavaOptAtomType$ value ) {
		orig.setPKey( value );
		copyPKeyToRec();
	}

	@Override
	public boolean getIsNew() {
		return( orig.getIsNew() );
	}

	@Override
	public void setIsNew( boolean value ) {
		orig.setIsNew( value );
	}

	@Override
	public UUID getRequiredSecUserId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredSecUserId(UUID value) {
		if (getPKey() != value) {
			setPKey(value);
			optionalComponentsSecDev = null;
			optionalLookupDefDev = null;
			optionalComponentsSecSess = null;
			optionalChildrenSecProxy = null;
			optionalChildrenSecGrpMemb = null;
			optionalChildrenTSecGrpMemb = null;
		}
	}

	@Override
	public String getRequiredLoginId() {
		return( getSecUserRec().getRequiredLoginId() );
	}

	@Override
	public void setRequiredLoginId( String value ) {
		if( getSecUserRec().getRequiredLoginId() != value ) {
			getSecUserRec().setRequiredLoginId( value );
		}
	}

	@Override
	public String getRequiredEMailAddress() {
		return( getSecUserRec().getRequiredEMailAddress() );
	}

	@Override
	public void setRequiredEMailAddress( String value ) {
		if( getSecUserRec().getRequiredEMailAddress() != value ) {
			getSecUserRec().setRequiredEMailAddress( value );
		}
	}

	@Override
	public UUID getOptionalEMailConfirmUuid() {
		return( getSecUserRec().getOptionalEMailConfirmUuid() );
	}

	@Override
	public void setOptionalEMailConfirmUuid( UUID value ) {
		if( getSecUserRec().getOptionalEMailConfirmUuid() != value ) {
			getSecUserRec().setOptionalEMailConfirmUuid( value );
		}
	}

	@Override
	public UUID getOptionalDfltDevUserId() {
		return( getSecUserRec().getOptionalDfltDevUserId() );
	}

	@Override
	public String getOptionalDfltDevName() {
		return( getSecUserRec().getOptionalDfltDevName() );
	}

	@Override
	public String getRequiredPasswordHash() {
		return( getSecUserRec().getRequiredPasswordHash() );
	}

	@Override
	public void setRequiredPasswordHash( String value ) {
		if( getSecUserRec().getRequiredPasswordHash() != value ) {
			getSecUserRec().setRequiredPasswordHash( value );
		}
	}

	@Override
	public UUID getOptionalPasswordResetUuid() {
		return( getSecUserRec().getOptionalPasswordResetUuid() );
	}

	@Override
	public void setOptionalPasswordResetUuid( UUID value ) {
		if( getSecUserRec().getOptionalPasswordResetUuid() != value ) {
			getSecUserRec().setOptionalPasswordResetUuid( value );
		}
	}

	@Override
	public List<IGiKbSecDeviceObj> getOptionalComponentsSecDev() {
		List<IGiKbSecDeviceObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecDeviceTableObj().readSecDeviceByUserIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecDeviceObj> getOptionalComponentsSecDev( boolean forceRead ) {
		List<IGiKbSecDeviceObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecDeviceTableObj().readSecDeviceByUserIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public IGiKbSecDeviceObj getOptionalLookupDefDev() {
		return( getOptionalLookupDefDev( false ) );
	}

	@Override
	public IGiKbSecDeviceObj getOptionalLookupDefDev( boolean forceRead ) {
		if( forceRead || ( optionalLookupDefDev == null ) ) {
			boolean anyMissing = false;
			if( getSecUserRec().getOptionalDfltDevUserId() == null ) {
				anyMissing = true;
			}
			if( getSecUserRec().getOptionalDfltDevName() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbSecDeviceObj obj = ((IGiKbSchemaObj)getOrigAsSecUser().getSchema()).getSecDeviceTableObj().readSecDeviceByIdIdx( getSecUserRec().getOptionalDfltDevUserId(),
					getSecUserRec().getOptionalDfltDevName() );
				optionalLookupDefDev = obj;
			}
		}
		return( optionalLookupDefDev );
	}

	@Override
	public void setOptionalLookupDefDev( IGiKbSecDeviceObj value ) {
		if( rec == null ) {
			getSecUserRec();
		}
		if( value != null ) {
			optionalLookupDefDev = value;
			getSecUserRec().setOptionalLookupDefDev(value.getSecDeviceRec());
		}
		else {
			optionalLookupDefDev = null;
			getSecUserRec().setOptionalLookupDefDev((IGiKbSecDevice)null);
		}
		optionalLookupDefDev = value;
	}

	@Override
	public List<IGiKbSecSessionObj> getOptionalComponentsSecSess() {
		List<IGiKbSecSessionObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecSessionTableObj().readSecSessionBySecUserIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecSessionObj> getOptionalComponentsSecSess( boolean forceRead ) {
		List<IGiKbSecSessionObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecSessionTableObj().readSecSessionBySecUserIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecSessionObj> getOptionalChildrenSecProxy() {
		List<IGiKbSecSessionObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecSessionTableObj().readSecSessionBySecProxyIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecSessionObj> getOptionalChildrenSecProxy( boolean forceRead ) {
		List<IGiKbSecSessionObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecSessionTableObj().readSecSessionBySecProxyIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpMembObj> getOptionalChildrenSecGrpMemb() {
		List<IGiKbSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpMembTableObj().readSecGrpMembByUserIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpMembObj> getOptionalChildrenSecGrpMemb( boolean forceRead ) {
		List<IGiKbSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpMembTableObj().readSecGrpMembByUserIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> getOptionalChildrenTSecGrpMemb() {
		List<IGiKbTSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpMembTableObj().readTSecGrpMembByUserIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> getOptionalChildrenTSecGrpMemb( boolean forceRead ) {
		List<IGiKbTSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpMembTableObj().readTSecGrpMembByUserIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				rec.setPKey(getPKey());
			}
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				setPKey(rec.getPKey());
			}
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbSecUser origRec = getOrigAsSecUser().getSecUserRec();
		IGiKbSecUser myRec = getSecUserRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbSecUser origRec = getOrigAsSecUser().getSecUserRec();
		IGiKbSecUser myRec = getSecUserRec();
		myRec.set( origRec );
	}
}
