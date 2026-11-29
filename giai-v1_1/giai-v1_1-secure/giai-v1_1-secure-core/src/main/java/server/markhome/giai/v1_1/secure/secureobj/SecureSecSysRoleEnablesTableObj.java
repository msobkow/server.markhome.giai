// Description: Java 25 Table Object implementation for SecSysRoleEnables.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public class SecureSecSysRoleEnablesTableObj
	implements ISecureSecSysRoleEnablesTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = ISecureSecSysRoleEnables.CLASS_CODE;
	protected static final int backingClassCode = ISecureSecSysRoleEnables.CLASS_CODE;
	private Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj> members;
	private Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj> allSecSysRoleEnables;
	private Map< ISecureSecSysRoleEnablesBySysRoleIdxKey,
		Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > > indexBySysRoleIdx;
	private Map< ISecureSecSysRoleEnablesByNameIdxKey,
		Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > > indexByNameIdx;
	public static String TABLE_NAME = "SecSysRoleEnables";
	public static String TABLE_DBNAME = "secsysroleenables";

	public SecureSecSysRoleEnablesTableObj() {
		schema = null;
		members = new HashMap<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj>();
		allSecSysRoleEnables = null;
		indexBySysRoleIdx = null;
		indexByNameIdx = null;
	}

	public SecureSecSysRoleEnablesTableObj( ISecureSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj>();
		allSecSysRoleEnables = null;
		indexBySysRoleIdx = null;
		indexByNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return SecureSecSysRoleEnablesTableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(SecureSecSysRoleEnablesTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public ISecureSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( ISecureSchemaObj value ) {
		schema = (IBusModelSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allSecSysRoleEnables = null;
		indexBySysRoleIdx = null;
		indexByNameIdx = null;
		List<ISecureSecSysRoleEnablesObj> toForget = new LinkedList<ISecureSecSysRoleEnablesObj>();
		ISecureSecSysRoleEnablesObj cur = null;
		Iterator<ISecureSecSysRoleEnablesObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	SecureSecSysRoleEnablesObj.
	 */
	@Override
	public ISecureSecSysRoleEnablesObj newInstance() {
		ISecureSecSysRoleEnablesObj inst = new SecureSecSysRoleEnablesObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	SecureSecSysRoleEnablesObj.
	 */
	@Override
	public ISecureSecSysRoleEnablesEditObj newEditInstance( ISecureSecSysRoleEnablesObj orig ) {
		ISecureSecSysRoleEnablesEditObj edit = new SecureSecSysRoleEnablesEditObj( orig );
		return( edit );
	}

	@Override
	public ISecureSecSysRoleEnablesObj constructByClassCode( int backingClassCode ) {
		ISecureSecSysRoleEnablesObj obj = null;
		if( backingClassCode == ISecureSecSysRoleEnables.CLASS_CODE) {
			obj = ((ISecureSchemaObj)schema).getSecSysRoleEnablesTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public ISecureSecSysRoleEnablesObj realiseSecSysRoleEnables( ISecureSecSysRoleEnablesObj Obj ) {
		ISecureSecSysRoleEnablesObj obj = Obj;
		ISecureSecSysRoleEnablesPKey pkey = obj.getPKey();
		ISecureSecSysRoleEnablesObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ISecureSecSysRoleEnablesObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexBySysRoleIdx != null ) {
				ISecureSecSysRoleEnablesBySysRoleIdxKey keySysRoleIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
				keySysRoleIdx.setRequiredSecSysRoleId( keepObj.getRequiredSecSysRoleId() );
				Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > mapSysRoleIdx = indexBySysRoleIdx.get( keySysRoleIdx );
				if( mapSysRoleIdx != null ) {
					mapSysRoleIdx.remove( keepObj.getPKey() );
					if( mapSysRoleIdx.size() <= 0 ) {
						indexBySysRoleIdx.remove( keySysRoleIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				ISecureSecSysRoleEnablesByNameIdxKey keyNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
				keyNameIdx.setRequiredEnableName( keepObj.getRequiredEnableName() );
				Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > mapNameIdx = indexByNameIdx.get( keyNameIdx );
				if( mapNameIdx != null ) {
					mapNameIdx.remove( keepObj.getPKey() );
					if( mapNameIdx.size() <= 0 ) {
						indexByNameIdx.remove( keyNameIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexBySysRoleIdx != null ) {
				ISecureSecSysRoleEnablesBySysRoleIdxKey keySysRoleIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
				keySysRoleIdx.setRequiredSecSysRoleId( keepObj.getRequiredSecSysRoleId() );
				Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > mapSysRoleIdx = indexBySysRoleIdx.get( keySysRoleIdx );
				if( mapSysRoleIdx != null ) {
					mapSysRoleIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				ISecureSecSysRoleEnablesByNameIdxKey keyNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
				keyNameIdx.setRequiredEnableName( keepObj.getRequiredEnableName() );
				Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > mapNameIdx = indexByNameIdx.get( keyNameIdx );
				if( mapNameIdx != null ) {
					mapNameIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allSecSysRoleEnables != null ) {
				allSecSysRoleEnables.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecSysRoleEnables != null ) {
				allSecSysRoleEnables.put( keepObj.getPKey(), keepObj );
			}

			if( indexBySysRoleIdx != null ) {
				ISecureSecSysRoleEnablesBySysRoleIdxKey keySysRoleIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
				keySysRoleIdx.setRequiredSecSysRoleId( keepObj.getRequiredSecSysRoleId() );
				Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > mapSysRoleIdx = indexBySysRoleIdx.get( keySysRoleIdx );
				if( mapSysRoleIdx != null ) {
					mapSysRoleIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				ISecureSecSysRoleEnablesByNameIdxKey keyNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
				keyNameIdx.setRequiredEnableName( keepObj.getRequiredEnableName() );
				Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > mapNameIdx = indexByNameIdx.get( keyNameIdx );
				if( mapNameIdx != null ) {
					mapNameIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public ISecureSecSysRoleEnablesObj createSecSysRoleEnables( ISecureSecSysRoleEnablesObj Obj ) {
		ISecureSecSysRoleEnablesObj obj = Obj;
		ISecureSecSysRoleEnables rec = obj.getSecSysRoleEnablesRec();
		schema.getSecureBackingStore().getTableSecSysRoleEnables().createSecSysRoleEnables(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public ISecureSecSysRoleEnablesObj readSecSysRoleEnables( ISecureSecSysRoleEnablesPKey pkey ) {
		return( readSecSysRoleEnables( pkey, false ) );
	}

	@Override
	public ISecureSecSysRoleEnablesObj readSecSysRoleEnables( ISecureSecSysRoleEnablesPKey pkey, boolean forceRead ) {
		ISecureSecSysRoleEnablesObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			ISecureSecSysRoleEnables readRec = schema.getSecureBackingStore().getTableSecSysRoleEnables().readDerivedByIdIdx( null,
						pkey.getRequiredSecSysRoleId(),
						pkey.getRequiredEnableName() );
			if( readRec != null ) {
				obj = schema.getSecSysRoleEnablesTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (ISecureSecSysRoleEnablesObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public ISecureSecSysRoleEnablesObj readSecSysRoleEnables( ICFKeyHash256 SecSysRoleId,
		String EnableName ) {
		return( readSecSysRoleEnables( SecSysRoleId,
			EnableName, false ) );
	}

	@Override
	public ISecureSecSysRoleEnablesObj readSecSysRoleEnables( ICFKeyHash256 SecSysRoleId,
		String EnableName, boolean forceRead ) {
		ISecureSecSysRoleEnablesObj obj = null;
		ISecureSecSysRoleEnables readRec = schema.getSecureBackingStore().getTableSecSysRoleEnables().readDerivedByIdIdx( null,
			SecSysRoleId,
			EnableName );
		if( readRec != null ) {
				obj = schema.getSecSysRoleEnablesTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (ISecureSecSysRoleEnablesObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public ISecureSecSysRoleEnablesObj readCachedSecSysRoleEnables( ISecureSecSysRoleEnablesPKey pkey ) {
		ISecureSecSysRoleEnablesObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecSysRoleEnables( ISecureSecSysRoleEnablesObj obj )
	{
		final String S_ProcName = "SecureSecSysRoleEnablesTableObj.reallyDeepDisposeSecSysRoleEnables() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		ISecureSecSysRoleEnablesPKey pkey = obj.getPKey();
		ISecureSecSysRoleEnablesObj existing = readCachedSecSysRoleEnables( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		ISecureSecSysRoleEnablesBySysRoleIdxKey keySysRoleIdx = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
		keySysRoleIdx.setRequiredSecSysRoleId( existing.getRequiredSecSysRoleId() );

		ISecureSecSysRoleEnablesByNameIdxKey keyNameIdx = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
		keyNameIdx.setRequiredEnableName( existing.getRequiredEnableName() );



		if( indexBySysRoleIdx != null ) {
			if( indexBySysRoleIdx.containsKey( keySysRoleIdx ) ) {
				indexBySysRoleIdx.get( keySysRoleIdx ).remove( pkey );
				if( indexBySysRoleIdx.get( keySysRoleIdx ).size() <= 0 ) {
					indexBySysRoleIdx.remove( keySysRoleIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( keyNameIdx ) ) {
				indexByNameIdx.get( keyNameIdx ).remove( pkey );
				if( indexByNameIdx.get( keyNameIdx ).size() <= 0 ) {
					indexByNameIdx.remove( keyNameIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeSecSysRoleEnables( ISecureSecSysRoleEnablesPKey pkey ) {
		ISecureSecSysRoleEnablesObj obj = readCachedSecSysRoleEnables( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public ISecureSecSysRoleEnablesObj lockSecSysRoleEnables( ISecureSecSysRoleEnablesPKey pkey ) {
		ISecureSecSysRoleEnablesObj locked = null;
		ISecureSecSysRoleEnables lockRec = schema.getSecureBackingStore().getTableSecSysRoleEnables().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecSysRoleEnablesTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (ISecureSecSysRoleEnablesObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecSysRoleEnables", pkey );
		}
		return( locked );
	}

	@Override
	public List<ISecureSecSysRoleEnablesObj> readAllSecSysRoleEnables() {
		return( readAllSecSysRoleEnables( false ) );
	}

	@Override
	public List<ISecureSecSysRoleEnablesObj> readAllSecSysRoleEnables( boolean forceRead ) {
		final String S_ProcName = "readAllSecSysRoleEnables";
		if( ( allSecSysRoleEnables == null ) || forceRead ) {
			Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj> map = new HashMap<ISecureSecSysRoleEnablesPKey,ISecureSecSysRoleEnablesObj>();
			allSecSysRoleEnables = map;
			ISecureSecSysRoleEnables[] recList = schema.getSecureBackingStore().getTableSecSysRoleEnables().readAllDerived( null );
			ISecureSecSysRoleEnables rec;
			ISecureSecSysRoleEnablesObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecSysRoleEnablesObj realised = (ISecureSecSysRoleEnablesObj)obj.realise();
			}
		}
		int len = allSecSysRoleEnables.size();
		ISecureSecSysRoleEnablesObj arr[] = new ISecureSecSysRoleEnablesObj[len];
		Iterator<ISecureSecSysRoleEnablesObj> valIter = allSecSysRoleEnables.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ISecureSecSysRoleEnablesObj> arrayList = new ArrayList<ISecureSecSysRoleEnablesObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecSysRoleEnablesObj> cmp = new Comparator<ISecureSecSysRoleEnablesObj>() {
			@Override
			public int compare( ISecureSecSysRoleEnablesObj lhs, ISecureSecSysRoleEnablesObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					ISecureSecSysRoleEnablesPKey lhsPKey = lhs.getPKey();
					ISecureSecSysRoleEnablesPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ISecureSecSysRoleEnablesObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureSecSysRoleEnablesObj> readCachedAllSecSysRoleEnables() {
		final String S_ProcName = "readCachedAllSecSysRoleEnables";
		ArrayList<ISecureSecSysRoleEnablesObj> arrayList = new ArrayList<ISecureSecSysRoleEnablesObj>();
		if( allSecSysRoleEnables != null ) {
			int len = allSecSysRoleEnables.size();
			ISecureSecSysRoleEnablesObj arr[] = new ISecureSecSysRoleEnablesObj[len];
			Iterator<ISecureSecSysRoleEnablesObj> valIter = allSecSysRoleEnables.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<ISecureSecSysRoleEnablesObj> cmp = new Comparator<ISecureSecSysRoleEnablesObj>() {
			public int compare( ISecureSecSysRoleEnablesObj lhs, ISecureSecSysRoleEnablesObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					ISecureSecSysRoleEnablesPKey lhsPKey = lhs.getPKey();
					ISecureSecSysRoleEnablesPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public ISecureSecSysRoleEnablesObj readSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName )
	{
		return( readSecSysRoleEnablesByIdIdx( SecSysRoleId,
			EnableName,
			false ) );
	}

	@Override
	public ISecureSecSysRoleEnablesObj readSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName, boolean forceRead )
	{
		ISecureSecSysRoleEnablesPKey pkey = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newPKey();
		pkey.setRequiredSecSysRoleId( SecSysRoleId );
		pkey.setRequiredEnableName( EnableName );
		ISecureSecSysRoleEnablesObj obj = readSecSysRoleEnables( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<ISecureSecSysRoleEnablesObj> readSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId )
	{
		return( readSecSysRoleEnablesBySysRoleIdx( SecSysRoleId,
			false ) );
	}

	@Override
	public List<ISecureSecSysRoleEnablesObj> readSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecSysRoleEnablesBySysRoleIdx";
		ISecureSecSysRoleEnablesBySysRoleIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
		key.setRequiredSecSysRoleId( SecSysRoleId );
		Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj> dict;
		if( indexBySysRoleIdx == null ) {
			indexBySysRoleIdx = new HashMap< ISecureSecSysRoleEnablesBySysRoleIdxKey,
				Map< ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > >();
		}
		if( ( ! forceRead ) && indexBySysRoleIdx.containsKey( key ) ) {
			dict = indexBySysRoleIdx.get( key );
		}
		else {
			dict = new HashMap<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj>();
			ISecureSecSysRoleEnablesObj obj;
			ISecureSecSysRoleEnables[] recList = schema.getSecureBackingStore().getTableSecSysRoleEnables().readDerivedBySysRoleIdx( null,
				SecSysRoleId );
			ISecureSecSysRoleEnables rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecSysRoleEnablesTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecSysRoleEnablesObj realised = (ISecureSecSysRoleEnablesObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexBySysRoleIdx.put( key, dict );
		}
		int len = dict.size();
		ISecureSecSysRoleEnablesObj arr[] = new ISecureSecSysRoleEnablesObj[len];
		Iterator<ISecureSecSysRoleEnablesObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ISecureSecSysRoleEnablesObj> arrayList = new ArrayList<ISecureSecSysRoleEnablesObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecSysRoleEnablesObj> cmp = new Comparator<ISecureSecSysRoleEnablesObj>() {
			@Override
			public int compare( ISecureSecSysRoleEnablesObj lhs, ISecureSecSysRoleEnablesObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					ISecureSecSysRoleEnablesPKey lhsPKey = lhs.getPKey();
					ISecureSecSysRoleEnablesPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ISecureSecSysRoleEnablesObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureSecSysRoleEnablesObj> readSecSysRoleEnablesByNameIdx( String EnableName )
	{
		return( readSecSysRoleEnablesByNameIdx( EnableName,
			false ) );
	}

	@Override
	public List<ISecureSecSysRoleEnablesObj> readSecSysRoleEnablesByNameIdx( String EnableName,
		boolean forceRead )
	{
		final String S_ProcName = "readSecSysRoleEnablesByNameIdx";
		ISecureSecSysRoleEnablesByNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
		key.setRequiredEnableName( EnableName );
		Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj> dict;
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< ISecureSecSysRoleEnablesByNameIdxKey,
				Map< ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > >();
		}
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			dict = indexByNameIdx.get( key );
		}
		else {
			dict = new HashMap<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj>();
			ISecureSecSysRoleEnablesObj obj;
			ISecureSecSysRoleEnables[] recList = schema.getSecureBackingStore().getTableSecSysRoleEnables().readDerivedByNameIdx( null,
				EnableName );
			ISecureSecSysRoleEnables rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecSysRoleEnablesTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecSysRoleEnablesObj realised = (ISecureSecSysRoleEnablesObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByNameIdx.put( key, dict );
		}
		int len = dict.size();
		ISecureSecSysRoleEnablesObj arr[] = new ISecureSecSysRoleEnablesObj[len];
		Iterator<ISecureSecSysRoleEnablesObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ISecureSecSysRoleEnablesObj> arrayList = new ArrayList<ISecureSecSysRoleEnablesObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecSysRoleEnablesObj> cmp = new Comparator<ISecureSecSysRoleEnablesObj>() {
			@Override
			public int compare( ISecureSecSysRoleEnablesObj lhs, ISecureSecSysRoleEnablesObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					ISecureSecSysRoleEnablesPKey lhsPKey = lhs.getPKey();
					ISecureSecSysRoleEnablesPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ISecureSecSysRoleEnablesObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public ISecureSecSysRoleEnablesObj readCachedSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName )
	{
		ISecureSecSysRoleEnablesObj obj = null;
		ISecureSecSysRoleEnablesPKey pkey = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newPKey();
		pkey.setRequiredSecSysRoleId( SecSysRoleId );
		pkey.setRequiredEnableName( EnableName );
		pkey.setRequiredSecSysRoleId( SecSysRoleId );
		pkey.setRequiredEnableName( EnableName );
		obj = readCachedSecSysRoleEnables( pkey );
		return( obj );
	}

	@Override
	public List<ISecureSecSysRoleEnablesObj> readCachedSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId )
	{
		final String S_ProcName = "readCachedSecSysRoleEnablesBySysRoleIdx";
		ISecureSecSysRoleEnablesBySysRoleIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
		key.setRequiredSecSysRoleId( SecSysRoleId );
		ArrayList<ISecureSecSysRoleEnablesObj> arrayList = new ArrayList<ISecureSecSysRoleEnablesObj>();
		if( indexBySysRoleIdx != null ) {
			Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj> dict;
			if( indexBySysRoleIdx.containsKey( key ) ) {
				dict = indexBySysRoleIdx.get( key );
				int len = dict.size();
				ISecureSecSysRoleEnablesObj arr[] = new ISecureSecSysRoleEnablesObj[len];
				Iterator<ISecureSecSysRoleEnablesObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ISecureSecSysRoleEnablesObj obj;
			Iterator<ISecureSecSysRoleEnablesObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ISecureSecSysRoleEnablesObj> cmp = new Comparator<ISecureSecSysRoleEnablesObj>() {
			@Override
			public int compare( ISecureSecSysRoleEnablesObj lhs, ISecureSecSysRoleEnablesObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					ISecureSecSysRoleEnablesPKey lhsPKey = lhs.getPKey();
					ISecureSecSysRoleEnablesPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<ISecureSecSysRoleEnablesObj> readCachedSecSysRoleEnablesByNameIdx( String EnableName )
	{
		final String S_ProcName = "readCachedSecSysRoleEnablesByNameIdx";
		ISecureSecSysRoleEnablesByNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
		key.setRequiredEnableName( EnableName );
		ArrayList<ISecureSecSysRoleEnablesObj> arrayList = new ArrayList<ISecureSecSysRoleEnablesObj>();
		if( indexByNameIdx != null ) {
			Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj> dict;
			if( indexByNameIdx.containsKey( key ) ) {
				dict = indexByNameIdx.get( key );
				int len = dict.size();
				ISecureSecSysRoleEnablesObj arr[] = new ISecureSecSysRoleEnablesObj[len];
				Iterator<ISecureSecSysRoleEnablesObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ISecureSecSysRoleEnablesObj obj;
			Iterator<ISecureSecSysRoleEnablesObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ISecureSecSysRoleEnablesObj> cmp = new Comparator<ISecureSecSysRoleEnablesObj>() {
			@Override
			public int compare( ISecureSecSysRoleEnablesObj lhs, ISecureSecSysRoleEnablesObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					ISecureSecSysRoleEnablesPKey lhsPKey = lhs.getPKey();
					ISecureSecSysRoleEnablesPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName )
	{
		ISecureSecSysRoleEnablesObj obj = readCachedSecSysRoleEnablesByIdIdx( SecSysRoleId,
				EnableName );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId )
	{
		final String S_ProcName = "deepDisposeSecSysRoleEnablesBySysRoleIdx";
		ISecureSecSysRoleEnablesObj obj;
		List<ISecureSecSysRoleEnablesObj> arrayList = readCachedSecSysRoleEnablesBySysRoleIdx( SecSysRoleId );
		if( arrayList != null )  {
			Iterator<ISecureSecSysRoleEnablesObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecSysRoleEnablesByNameIdx( String EnableName )
	{
		final String S_ProcName = "deepDisposeSecSysRoleEnablesByNameIdx";
		ISecureSecSysRoleEnablesObj obj;
		List<ISecureSecSysRoleEnablesObj> arrayList = readCachedSecSysRoleEnablesByNameIdx( EnableName );
		if( arrayList != null )  {
			Iterator<ISecureSecSysRoleEnablesObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public ISecureSecSysRoleEnablesObj updateSecSysRoleEnables( ISecureSecSysRoleEnablesObj Obj ) {
		ISecureSecSysRoleEnablesObj obj = Obj;
		schema.getSecureBackingStore().getTableSecSysRoleEnables().updateSecSysRoleEnables( null,
			Obj.getSecSysRoleEnablesRec() );
		obj = (ISecureSecSysRoleEnablesObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecSysRoleEnables( ISecureSecSysRoleEnablesObj Obj ) {
		ISecureSecSysRoleEnablesObj obj = Obj;
		schema.getSecureBackingStore().getTableSecSysRoleEnables().deleteSecSysRoleEnables( null,
			obj.getSecSysRoleEnablesRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName )
	{
		ISecureSecSysRoleEnablesObj obj = readSecSysRoleEnables(SecSysRoleId,
				EnableName);
		if( obj != null ) {
			ISecureSecSysRoleEnablesEditObj editObj = (ISecureSecSysRoleEnablesEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ISecureSecSysRoleEnablesEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeSecSysRoleEnablesByIdIdx( SecSysRoleId,
				EnableName );
	}

	@Override
	public void deleteSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId )
	{
		ISecureSecSysRoleEnablesBySysRoleIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newBySysRoleIdxKey();
		key.setRequiredSecSysRoleId( SecSysRoleId );
		if( indexBySysRoleIdx == null ) {
			indexBySysRoleIdx = new HashMap< ISecureSecSysRoleEnablesBySysRoleIdxKey,
				Map< ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > >();
		}
		if( indexBySysRoleIdx.containsKey( key ) ) {
			Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj> dict = indexBySysRoleIdx.get( key );
			schema.getSecureBackingStore().getTableSecSysRoleEnables().deleteSecSysRoleEnablesBySysRoleIdx( null,
				SecSysRoleId );
			Iterator<ISecureSecSysRoleEnablesObj> iter = dict.values().iterator();
			ISecureSecSysRoleEnablesObj obj;
			List<ISecureSecSysRoleEnablesObj> toForget = new LinkedList<ISecureSecSysRoleEnablesObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexBySysRoleIdx.remove( key );
		}
		else {
			schema.getSecureBackingStore().getTableSecSysRoleEnables().deleteSecSysRoleEnablesBySysRoleIdx( null,
				SecSysRoleId );
		}
		deepDisposeSecSysRoleEnablesBySysRoleIdx( SecSysRoleId );
	}

	@Override
	public void deleteSecSysRoleEnablesByNameIdx( String EnableName )
	{
		ISecureSecSysRoleEnablesByNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRoleEnables().newByNameIdxKey();
		key.setRequiredEnableName( EnableName );
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< ISecureSecSysRoleEnablesByNameIdxKey,
				Map< ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj > >();
		}
		if( indexByNameIdx.containsKey( key ) ) {
			Map<ISecureSecSysRoleEnablesPKey, ISecureSecSysRoleEnablesObj> dict = indexByNameIdx.get( key );
			schema.getSecureBackingStore().getTableSecSysRoleEnables().deleteSecSysRoleEnablesByNameIdx( null,
				EnableName );
			Iterator<ISecureSecSysRoleEnablesObj> iter = dict.values().iterator();
			ISecureSecSysRoleEnablesObj obj;
			List<ISecureSecSysRoleEnablesObj> toForget = new LinkedList<ISecureSecSysRoleEnablesObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByNameIdx.remove( key );
		}
		else {
			schema.getSecureBackingStore().getTableSecSysRoleEnables().deleteSecSysRoleEnablesByNameIdx( null,
				EnableName );
		}
		deepDisposeSecSysRoleEnablesByNameIdx( EnableName );
	}
}