// Description: Java 25 Table Object implementation for TopProject.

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

public class InterNetTopProjectTableObj
	implements IInterNetTopProjectTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = IInterNetTopProject.CLASS_CODE;
	protected static final int backingClassCode = IInterNetTopProject.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj> allTopProject;
	private Map< IInterNetTopProjectByTenantIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj > > indexByTenantIdx;
	private Map< IInterNetTopProjectByTopDomainIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj > > indexByTopDomainIdx;
	private Map< IInterNetTopProjectByNameIdxKey,
		IInterNetTopProjectObj > indexByNameIdx;
	public static String TABLE_NAME = "TopProject";
	public static String TABLE_DBNAME = "tprjdef";

	public InterNetTopProjectTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj>();
		allTopProject = null;
		indexByTenantIdx = null;
		indexByTopDomainIdx = null;
		indexByNameIdx = null;
	}

	public InterNetTopProjectTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj>();
		allTopProject = null;
		indexByTenantIdx = null;
		indexByTopDomainIdx = null;
		indexByNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return InterNetTopProjectTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(InterNetTopProjectTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IInterNetSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IInterNetSchemaObj value ) {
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
		return( IInterNetTenantObj.class );
	}


	@Override
	public void minimizeMemory() {
		allTopProject = null;
		indexByTenantIdx = null;
		indexByTopDomainIdx = null;
		indexByNameIdx = null;
		List<IInterNetTopProjectObj> toForget = new LinkedList<IInterNetTopProjectObj>();
		IInterNetTopProjectObj cur = null;
		Iterator<IInterNetTopProjectObj> iter = members.values().iterator();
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
	 *	InterNetTopProjectObj.
	 */
	@Override
	public IInterNetTopProjectObj newInstance() {
		IInterNetTopProjectObj inst = new InterNetTopProjectObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetTopProjectObj.
	 */
	@Override
	public IInterNetTopProjectEditObj newEditInstance( IInterNetTopProjectObj orig ) {
		IInterNetTopProjectEditObj edit = new InterNetTopProjectEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetTopProjectObj constructByClassCode( int backingClassCode ) {
		IInterNetTopProjectObj obj = null;
		if( backingClassCode == IInterNetTopProject.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getTopProjectTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetTopProjectObj realiseTopProject( IInterNetTopProjectObj Obj ) {
		IInterNetTopProjectObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetTopProjectObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetTopProjectObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IInterNetTopProjectByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByTopDomainIdx != null ) {
				IInterNetTopProjectByTopDomainIdxKey keyTopDomainIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTopDomainIdxKey();
				keyTopDomainIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj > mapTopDomainIdx = indexByTopDomainIdx.get( keyTopDomainIdx );
				if( mapTopDomainIdx != null ) {
					mapTopDomainIdx.remove( keepObj.getPKey() );
					if( mapTopDomainIdx.size() <= 0 ) {
						indexByTopDomainIdx.remove( keyTopDomainIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTopProjectByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByNameIdxKey();
				keyNameIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IInterNetTopProjectByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTopDomainIdx != null ) {
				IInterNetTopProjectByTopDomainIdxKey keyTopDomainIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTopDomainIdxKey();
				keyTopDomainIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj > mapTopDomainIdx = indexByTopDomainIdx.get( keyTopDomainIdx );
				if( mapTopDomainIdx != null ) {
					mapTopDomainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTopProjectByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByNameIdxKey();
				keyNameIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allTopProject != null ) {
				allTopProject.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allTopProject != null ) {
				allTopProject.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IInterNetTopProjectByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTopDomainIdx != null ) {
				IInterNetTopProjectByTopDomainIdxKey keyTopDomainIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTopDomainIdxKey();
				keyTopDomainIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj > mapTopDomainIdx = indexByTopDomainIdx.get( keyTopDomainIdx );
				if( mapTopDomainIdx != null ) {
					mapTopDomainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTopProjectByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByNameIdxKey();
				keyNameIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetTopProjectObj createTopProject( IInterNetTopProjectObj Obj ) {
		IInterNetTopProjectObj obj = Obj;
		IInterNetTopProject rec = obj.getTopProjectRec();
		schema.getInterNetBackingStore().getTableTopProject().createTopProject(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetTopProjectObj readTopProject( $implCommaIJavaOptAtomType$ pkey ) {
		return( readTopProject( pkey, false ) );
	}

	@Override
	public IInterNetTopProjectObj readTopProject( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetTopProjectObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetTopProject readRec = schema.getInterNetBackingStore().getTableTopProject().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getTopProjectTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetTopProjectObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetTopProjectObj readCachedTopProject( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTopProjectObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeTopProject( IInterNetTopProjectObj obj )
	{
		final String S_ProcName = "InterNetTopProjectTableObj.reallyDeepDisposeTopProject() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetTopProjectObj existing = readCachedTopProject( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetTopProjectByTenantIdxKey keyTenantIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IInterNetTopProjectByTopDomainIdxKey keyTopDomainIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTopDomainIdxKey();
		keyTopDomainIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );

		IInterNetTopProjectByNameIdxKey keyNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByNameIdxKey();
		keyNameIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getSubProjectTableObj().deepDisposeSubProjectByTopProjectIdx( existing.getRequiredId() );

		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByTopDomainIdx != null ) {
			if( indexByTopDomainIdx.containsKey( keyTopDomainIdx ) ) {
				indexByTopDomainIdx.get( keyTopDomainIdx ).remove( pkey );
				if( indexByTopDomainIdx.get( keyTopDomainIdx ).size() <= 0 ) {
					indexByTopDomainIdx.remove( keyTopDomainIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}


	}
	@Override
	public void deepDisposeTopProject( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTopProjectObj obj = readCachedTopProject( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetTopProjectObj lockTopProject( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTopProjectObj locked = null;
		IInterNetTopProject lockRec = schema.getInterNetBackingStore().getTableTopProject().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getTopProjectTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetTopProjectObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockTopProject", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetTopProjectObj> readAllTopProject() {
		return( readAllTopProject( false ) );
	}

	@Override
	public List<IInterNetTopProjectObj> readAllTopProject( boolean forceRead ) {
		final String S_ProcName = "readAllTopProject";
		if( ( allTopProject == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetTopProjectObj>();
			allTopProject = map;
			IInterNetTopProject[] recList = schema.getInterNetBackingStore().getTableTopProject().readAllDerived( null );
			IInterNetTopProject rec;
			IInterNetTopProjectObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTopProjectObj realised = (IInterNetTopProjectObj)obj.realise();
			}
		}
		int len = allTopProject.size();
		IInterNetTopProjectObj arr[] = new IInterNetTopProjectObj[len];
		Iterator<IInterNetTopProjectObj> valIter = allTopProject.values().iterator();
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
		ArrayList<IInterNetTopProjectObj> arrayList = new ArrayList<IInterNetTopProjectObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTopProjectObj> cmp = new Comparator<IInterNetTopProjectObj>() {
			@Override
			public int compare( IInterNetTopProjectObj lhs, IInterNetTopProjectObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IInterNetTopProjectObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetTopProjectObj> readCachedAllTopProject() {
		final String S_ProcName = "readCachedAllTopProject";
		ArrayList<IInterNetTopProjectObj> arrayList = new ArrayList<IInterNetTopProjectObj>();
		if( allTopProject != null ) {
			int len = allTopProject.size();
			IInterNetTopProjectObj arr[] = new IInterNetTopProjectObj[len];
			Iterator<IInterNetTopProjectObj> valIter = allTopProject.values().iterator();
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
		Comparator<IInterNetTopProjectObj> cmp = new Comparator<IInterNetTopProjectObj>() {
			public int compare( IInterNetTopProjectObj lhs, IInterNetTopProjectObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IInterNetTopProjectObj readTopProjectByIdIdx( ICFKeyHash256 Id )
	{
		return( readTopProjectByIdIdx( Id,
			false ) );
	}

	@Override
	public IInterNetTopProjectObj readTopProjectByIdIdx( ICFKeyHash256 Id, boolean forceRead )
	{
		IInterNetTopProjectObj obj = readTopProject( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IInterNetTopProjectObj> readTopProjectByTenantIdx( ICFKeyHash256 TenantId )
	{
		return( readTopProjectByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IInterNetTopProjectObj> readTopProjectByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readTopProjectByTenantIdx";
		IInterNetTopProjectByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetTopProjectByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTopProjectObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj>();
			IInterNetTopProjectObj obj;
			IInterNetTopProject[] recList = schema.getInterNetBackingStore().getTableTopProject().readDerivedByTenantIdx( null,
				TenantId );
			IInterNetTopProject rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTopProjectTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTopProjectObj realised = (IInterNetTopProjectObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetTopProjectObj arr[] = new IInterNetTopProjectObj[len];
		Iterator<IInterNetTopProjectObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetTopProjectObj> arrayList = new ArrayList<IInterNetTopProjectObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTopProjectObj> cmp = new Comparator<IInterNetTopProjectObj>() {
			@Override
			public int compare( IInterNetTopProjectObj lhs, IInterNetTopProjectObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IInterNetTopProjectObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetTopProjectObj> readTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId )
	{
		return( readTopProjectByTopDomainIdx( TopDomainId,
			false ) );
	}

	@Override
	public List<IInterNetTopProjectObj> readTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId,
		boolean forceRead )
	{
		final String S_ProcName = "readTopProjectByTopDomainIdx";
		IInterNetTopProjectByTopDomainIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTopDomainIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj> dict;
		if( indexByTopDomainIdx == null ) {
			indexByTopDomainIdx = new HashMap< IInterNetTopProjectByTopDomainIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTopProjectObj > >();
		}
		if( ( ! forceRead ) && indexByTopDomainIdx.containsKey( key ) ) {
			dict = indexByTopDomainIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj>();
			IInterNetTopProjectObj obj;
			IInterNetTopProject[] recList = schema.getInterNetBackingStore().getTableTopProject().readDerivedByTopDomainIdx( null,
				TopDomainId );
			IInterNetTopProject rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTopProjectTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTopProjectObj realised = (IInterNetTopProjectObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTopDomainIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetTopProjectObj arr[] = new IInterNetTopProjectObj[len];
		Iterator<IInterNetTopProjectObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetTopProjectObj> arrayList = new ArrayList<IInterNetTopProjectObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTopProjectObj> cmp = new Comparator<IInterNetTopProjectObj>() {
			@Override
			public int compare( IInterNetTopProjectObj lhs, IInterNetTopProjectObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IInterNetTopProjectObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IInterNetTopProjectObj readTopProjectByNameIdx( ICFKeyHash256 TopDomainId,
		String Name )
	{
		return( readTopProjectByNameIdx( TopDomainId,
			Name,
			false ) );
	}

	@Override
	public IInterNetTopProjectObj readTopProjectByNameIdx( ICFKeyHash256 TopDomainId,
		String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetTopProjectByNameIdxKey,
				IInterNetTopProjectObj >();
		}
		IInterNetTopProjectByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByNameIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		IInterNetTopProjectObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IInterNetTopProject rec = schema.getInterNetBackingStore().getTableTopProject().readDerivedByNameIdx( null,
				TopDomainId,
				Name );
			if( rec != null ) {
				obj = schema.getTopProjectTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetTopProjectObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetTopProjectObj readCachedTopProjectByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetTopProjectObj obj = null;
		obj = readCachedTopProject( Id );
		return( obj );
	}

	@Override
	public List<IInterNetTopProjectObj> readCachedTopProjectByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "readCachedTopProjectByTenantIdx";
		IInterNetTopProjectByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IInterNetTopProjectObj> arrayList = new ArrayList<IInterNetTopProjectObj>();
		if( indexByTenantIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IInterNetTopProjectObj arr[] = new IInterNetTopProjectObj[len];
				Iterator<IInterNetTopProjectObj> valIter = dict.values().iterator();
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
			IInterNetTopProjectObj obj;
			Iterator<IInterNetTopProjectObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetTopProjectObj> cmp = new Comparator<IInterNetTopProjectObj>() {
			@Override
			public int compare( IInterNetTopProjectObj lhs, IInterNetTopProjectObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IInterNetTopProjectObj> readCachedTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId )
	{
		final String S_ProcName = "readCachedTopProjectByTopDomainIdx";
		IInterNetTopProjectByTopDomainIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTopDomainIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		ArrayList<IInterNetTopProjectObj> arrayList = new ArrayList<IInterNetTopProjectObj>();
		if( indexByTopDomainIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj> dict;
			if( indexByTopDomainIdx.containsKey( key ) ) {
				dict = indexByTopDomainIdx.get( key );
				int len = dict.size();
				IInterNetTopProjectObj arr[] = new IInterNetTopProjectObj[len];
				Iterator<IInterNetTopProjectObj> valIter = dict.values().iterator();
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
			IInterNetTopProjectObj obj;
			Iterator<IInterNetTopProjectObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetTopProjectObj> cmp = new Comparator<IInterNetTopProjectObj>() {
			@Override
			public int compare( IInterNetTopProjectObj lhs, IInterNetTopProjectObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IInterNetTopProjectObj readCachedTopProjectByNameIdx( ICFKeyHash256 TopDomainId,
		String Name )
	{
		IInterNetTopProjectObj obj = null;
		IInterNetTopProjectByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByNameIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IInterNetTopProjectObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IInterNetTopProjectObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public void deepDisposeTopProjectByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetTopProjectObj obj = readCachedTopProjectByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeTopProjectByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "deepDisposeTopProjectByTenantIdx";
		IInterNetTopProjectObj obj;
		List<IInterNetTopProjectObj> arrayList = readCachedTopProjectByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IInterNetTopProjectObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId )
	{
		final String S_ProcName = "deepDisposeTopProjectByTopDomainIdx";
		IInterNetTopProjectObj obj;
		List<IInterNetTopProjectObj> arrayList = readCachedTopProjectByTopDomainIdx( TopDomainId );
		if( arrayList != null )  {
			Iterator<IInterNetTopProjectObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTopProjectByNameIdx( ICFKeyHash256 TopDomainId,
		String Name )
	{
		IInterNetTopProjectObj obj = readCachedTopProjectByNameIdx( TopDomainId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetTopProjectObj updateTopProject( IInterNetTopProjectObj Obj ) {
		IInterNetTopProjectObj obj = Obj;
		schema.getInterNetBackingStore().getTableTopProject().updateTopProject( null,
			Obj.getTopProjectRec() );
		obj = (IInterNetTopProjectObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteTopProject( IInterNetTopProjectObj Obj ) {
		IInterNetTopProjectObj obj = Obj;
		schema.getInterNetBackingStore().getTableTopProject().deleteTopProject( null,
			obj.getTopProjectRec() );
		Obj.forget();
	}

	@Override
	public void deleteTopProjectByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetTopProjectObj obj = readTopProject(Id);
		if( obj != null ) {
			IInterNetTopProjectEditObj editObj = (IInterNetTopProjectEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetTopProjectEditObj)obj.beginEdit();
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
		deepDisposeTopProjectByIdIdx( Id );
	}

	@Override
	public void deleteTopProjectByTenantIdx( ICFKeyHash256 TenantId )
	{
		IInterNetTopProjectByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetTopProjectByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTopProjectObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj> dict = indexByTenantIdx.get( key );
			schema.getInterNetBackingStore().getTableTopProject().deleteTopProjectByTenantIdx( null,
				TenantId );
			Iterator<IInterNetTopProjectObj> iter = dict.values().iterator();
			IInterNetTopProjectObj obj;
			List<IInterNetTopProjectObj> toForget = new LinkedList<IInterNetTopProjectObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			schema.getInterNetBackingStore().getTableTopProject().deleteTopProjectByTenantIdx( null,
				TenantId );
		}
		deepDisposeTopProjectByTenantIdx( TenantId );
	}

	@Override
	public void deleteTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId )
	{
		IInterNetTopProjectByTopDomainIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByTopDomainIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		if( indexByTopDomainIdx == null ) {
			indexByTopDomainIdx = new HashMap< IInterNetTopProjectByTopDomainIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTopProjectObj > >();
		}
		if( indexByTopDomainIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopProjectObj> dict = indexByTopDomainIdx.get( key );
			schema.getInterNetBackingStore().getTableTopProject().deleteTopProjectByTopDomainIdx( null,
				TopDomainId );
			Iterator<IInterNetTopProjectObj> iter = dict.values().iterator();
			IInterNetTopProjectObj obj;
			List<IInterNetTopProjectObj> toForget = new LinkedList<IInterNetTopProjectObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTopDomainIdx.remove( key );
		}
		else {
			schema.getInterNetBackingStore().getTableTopProject().deleteTopProjectByTopDomainIdx( null,
				TopDomainId );
		}
		deepDisposeTopProjectByTopDomainIdx( TopDomainId );
	}

	@Override
	public void deleteTopProjectByNameIdx( ICFKeyHash256 TopDomainId,
		String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetTopProjectByNameIdxKey,
				IInterNetTopProjectObj >();
		}
		IInterNetTopProjectByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopProject().newByNameIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		IInterNetTopProjectObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getInterNetBackingStore().getTableTopProject().deleteTopProjectByNameIdx( null,
				TopDomainId,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableTopProject().deleteTopProjectByNameIdx( null,
				TopDomainId,
				Name );
		}
		deepDisposeTopProjectByNameIdx( TopDomainId,
				Name );
	}
}