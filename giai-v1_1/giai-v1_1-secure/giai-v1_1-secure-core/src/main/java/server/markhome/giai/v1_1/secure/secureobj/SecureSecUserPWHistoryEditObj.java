// Description: Java 25 edit object instance implementation for Secure SecUserPWHistory.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.secure.secureobj;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public class SecureSecUserPWHistoryEditObj
	implements ISecureSecUserPWHistoryEditObj
{
	protected ISecureSecUserPWHistoryObj orig;
	protected ISecureSecUserPWHistory rec;

	public SecureSecUserPWHistoryEditObj( ISecureSecUserPWHistoryObj argOrig ) {
		orig = argOrig;
		getRec();
		ISecureSecUserPWHistory origRec = orig.getRec();
		rec.set( origRec );
	}

	@Override
	public int getClassCode() {
		return( ((ISecureSchemaObj)orig.getSchema()).getSecUserPWHistoryTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "SecUserPWHistory" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		LocalDateTime val = rec.getRequiredPWSetStamp();
		if (val != null) {
			objName = CFXmlUtil.formatTimestamp(val);
		}
		else {
			objName = "";
		}
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof ISecureClusterObj ) {
					break;
				}
				else if( container instanceof ISecureTenantObj ) {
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
				if( container instanceof ISecureClusterObj ) {
					break;
				}
				else if( container instanceof ISecureTenantObj ) {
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
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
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
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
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
	public ISecureSecUserPWHistoryObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		ISecureSecUserPWHistoryObj retobj = getSchema().getSecUserPWHistoryTableObj().realiseSecUserPWHistory( (ISecureSecUserPWHistoryObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsSecUserPWHistory().forget();
	}

	@Override
	public ISecureSecUserPWHistoryObj read() {
		ISecureSecUserPWHistoryObj retval = getOrigAsSecUserPWHistory().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public ISecureSecUserPWHistoryObj read( boolean forceRead ) {
		ISecureSecUserPWHistoryObj retval = getOrigAsSecUserPWHistory().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public ISecureSecUserPWHistoryObj create() {
		copyRecToOrig();
		ISecureSecUserPWHistoryObj retobj = ((ISecureSchemaObj)getOrigAsSecUserPWHistory().getSchema()).getSecUserPWHistoryTableObj().createSecUserPWHistory( getOrigAsSecUserPWHistory() );
		if( retobj == getOrigAsSecUserPWHistory() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public SecureSecUserPWHistoryEditObj update() {
		getSchema().getSecUserPWHistoryTableObj().updateSecUserPWHistory( (ISecureSecUserPWHistoryObj)this );
		return( null );
	}

	@Override
	public SecureSecUserPWHistoryEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getSecUserPWHistoryTableObj().deleteSecUserPWHistory( getOrigAsSecUserPWHistory() );
		return( null );
	}

	@Override
	public ISecureSecUserPWHistoryTableObj getSecUserPWHistoryTable() {
		return( orig.getSchema().getSecUserPWHistoryTableObj() );
	}

	@Override
	public ISecureSecUserPWHistoryEditObj getEdit() {
		return( (ISecureSecUserPWHistoryEditObj)this );
	}

	@Override
	public ISecureSecUserPWHistoryEditObj getEditAsSecUserPWHistory() {
		return( (ISecureSecUserPWHistoryEditObj)this );
	}

	@Override
	public ISecureSecUserPWHistoryEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public ISecureSecUserPWHistoryObj getOrig() {
		return( orig );
	}

	@Override
	public ISecureSecUserPWHistoryObj getOrigAsSecUserPWHistory() {
		return( (ISecureSecUserPWHistoryObj)orig );
	}

	@Override
	public ISecureSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( ISecureSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public ISecureSecUserPWHistory getRec() {
		if( rec == null ) {
			rec = getOrigAsSecUserPWHistory().getSchema().getSecureBackingStore().getSecureFactory().getFactorySecUserPWHistory().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( ISecureSecUserPWHistory value ) {
		if( rec != value ) {
			rec = value;
		}
	}

	@Override
	public ISecureSecUserPWHistory getSecUserPWHistoryRec() {
		return( (ISecureSecUserPWHistory)getRec() );
	}

	@Override
	public ISecureSecUserPWHistoryPKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( ISecureSecUserPWHistoryPKey value ) {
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
	public ICFKeyHash384 getRequiredSecUserId() {
		return( getPKey().getRequiredSecUserId() );
	}

	@Override
	public void setRequiredSecUserId(ICFKeyHash384 value) {
		if ((getPKey().getRequiredSecUserId() != value ) || ( getSecUserPWHistoryRec().getRequiredSecUserId() != value )) {
			getPKey().setRequiredSecUserId(value);
			getSecUserPWHistoryRec().setRequiredSecUserId( value );
		}
	}

	@Override
	public LocalDateTime getRequiredPWSetStamp() {
		return( getPKey().getRequiredPWSetStamp() );
	}

	@Override
	public void setRequiredPWSetStamp(LocalDateTime value) {
		if ((getPKey().getRequiredPWSetStamp() != value ) || ( getSecUserPWHistoryRec().getRequiredPWSetStamp() != value )) {
			getPKey().setRequiredPWSetStamp(value);
			getSecUserPWHistoryRec().setRequiredPWSetStamp( value );
		}
	}

	@Override
	public LocalDateTime getRequiredPWReplacedStamp() {
		return( getSecUserPWHistoryRec().getRequiredPWReplacedStamp() );
	}

	@Override
	public void setRequiredPWReplacedStamp( LocalDateTime value ) {
		if( getSecUserPWHistoryRec().getRequiredPWReplacedStamp() != value ) {
			getSecUserPWHistoryRec().setRequiredPWReplacedStamp( value );
		}
	}

	@Override
	public String getRequiredPasswordHash() {
		return( getSecUserPWHistoryRec().getRequiredPasswordHash() );
	}

	@Override
	public void setRequiredPasswordHash( String value ) {
		if( getSecUserPWHistoryRec().getRequiredPasswordHash() != value ) {
			getSecUserPWHistoryRec().setRequiredPasswordHash( value );
		}
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredSecUserId(getPKey().getRequiredSecUserId());
			rec.getPKey().setRequiredPWSetStamp(getPKey().getRequiredPWSetStamp());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredSecUserId(rec.getPKey().getRequiredSecUserId());
			getPKey().setRequiredPWSetStamp(rec.getPKey().getRequiredPWSetStamp());
		}
	}

	@Override
	public void copyRecToOrig() {
		ISecureSecUserPWHistory origRec = getOrigAsSecUserPWHistory().getSecUserPWHistoryRec();
		ISecureSecUserPWHistory myRec = getSecUserPWHistoryRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		ISecureSecUserPWHistory origRec = getOrigAsSecUserPWHistory().getSecUserPWHistoryRec();
		ISecureSecUserPWHistory myRec = getSecUserPWHistoryRec();
		myRec.set( origRec );
	}
}
